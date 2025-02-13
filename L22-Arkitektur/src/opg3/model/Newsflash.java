package opg3.model;

public class Newsflash {
    private String header;
    private String content;
    private int version = 1;

    public Newsflash(String header, String content){
        this.header = header;
        this.content = content;
    }

    public String getHeader() {
        return header;
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String toString() {
        return header + ", v. " + version;
    }
}
