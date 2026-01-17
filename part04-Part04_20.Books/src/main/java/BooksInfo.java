//notes area:
//
//
//

public class BooksInfo {
    private String title;
    private int pageNum;
    private int pubJ;

    public BooksInfo (String title, int pageNum, int pubJ) {
        this.title = title;
        this.pageNum = pageNum;
        this.pubJ = pubJ;
    }
    public String getTitle(){
        return title;
    }
    public int getPageNum(){
        return pageNum;
    }
    public int getPubJ() {
        return pubJ;
    }        
    
    @Override
    public String toString(){
       return "Title: " + this.title + ", " + this.pageNum + ", " + this.pubJ; 
    }
}
