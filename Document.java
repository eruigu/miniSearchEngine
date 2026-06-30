public class Document {

  // create class variable
  private String id;
  private String path;
  private String content;

  // initiate constructor 
  public Document(String id, String path, String content){
    this.id = id;
    this.path = path;
    this.content = content;
  }

  // create getters
  public String getId(){
    return id;
  }

  public String getPath(){
    return path;
  }

  public String getContent(){
    return content;
  }
}
