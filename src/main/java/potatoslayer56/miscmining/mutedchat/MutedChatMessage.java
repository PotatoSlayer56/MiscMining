package potatoslayer56.miscmining.mutedchat;

import org.json.JSONObject;

public class MutedChatMessage {
  private String content;
  private String user;

  public MutedChatMessage(String content, String user) {
    this.content = content;
    this.user = user;
  }

  public String getContent() {
    return this.content;
  }

  public String getUser() {
    return this.user;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public void setUser(String user) {
    this.user = user;
  }

  public JSONObject toJson() {
    JSONObject config = new JSONObject();
    config.put("user",user);
    config.put("content",content);
    return config;
  }

  public static MutedChatMessage fromJson(JSONObject json) {
    MutedChatMessage msg = new MutedChatMessage("","");
    msg.setContent(json.getString("content"));
    msg.setUser(json.getString("user"));
    return msg;
  }
}
