package potatoslayer56.miscmining.mutedchat;

import org.eclipse.paho.client.mqttv3.*;
import org.json.JSONObject;
import potatoslayer56.miscmining.MiscMining;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static potatoslayer56.miscmining.MiscMining.clientMessage;

public class MutedChat {
  public static String broker = "tcp://broker.emqx.io:1883";
  public static String topic = "MiscMiningMutedChat";
  private static int qos = 2;

  public static MqttClient mqttClient;

  public static List<String> mutedPlayers = new ArrayList<>();

  public static void connectToMqtt() {
    try {
      mqttClient = new MqttClient(broker,MqttClient.generateClientId());
      MqttConnectOptions connectOptions = new MqttConnectOptions();
      connectOptions.setCleanSession(true);
      connectOptions.setKeepAliveInterval(30);
      connectOptions.setAutomaticReconnect(true);
      connectOptions.setConnectionTimeout(60);
      mqttClient.connect(connectOptions);
      mqttClient.setCallback(new MqttCallback() {
        @Override
        public void connectionLost(Throwable throwable) {

        }

        @Override
        public void messageArrived(String s, MqttMessage mqttMessage) throws Exception {
          receiveMqttMessage(mqttMessage);
        }

        @Override
        public void deliveryComplete(IMqttDeliveryToken iMqttDeliveryToken) {

        }
      });
      mqttClient.subscribe(topic, qos);
      MiscMining.log("Connected to Mqtt");
    } catch (MqttException e) {
      MiscMining.log("Failed to connect to Mqtt");
    }
  }

  public static void sendMqttMessage(MutedChatMessage text){
      MqttMessage mqttMessage = new MqttMessage(text.toJson().toString().getBytes(StandardCharsets.UTF_8));
      mqttMessage.setQos(qos);
      try {
        mqttClient.publish(topic, mqttMessage);
      } catch (MqttException e) {
        throw new RuntimeException(e);
      }
  }

  public static void receiveMqttMessage(MqttMessage mqttMessage){
    MutedChatMessage msg = MutedChatMessage.fromJson(new JSONObject(mqttMessage.toString()));
    if (mutedPlayers.contains(msg.getUser().toLowerCase())) {
      clientMessage("§bMutedChat >> §a%s§f: %s".formatted(msg.getUser(),msg.getContent()));
    }
  }
}
