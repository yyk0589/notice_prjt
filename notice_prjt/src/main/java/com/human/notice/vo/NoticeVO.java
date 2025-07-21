package com.human.notice.vo;
import java.sql.Date;

public class NoticeVO {

    private int nIdx;
    private String nCategory;
    private String nTitle;
    private String nContent;
    private Date nRegdate;
    private Date nUpdate;
    private String nStatus;

    public int getnIdx() {
        return nIdx;
    }

    public void setnIdx(int nIdx) {
        this.nIdx = nIdx;
    }

    public String getnCategory() {
        return nCategory;
    }

    public void setnCategory(String nCategory) {
        this.nCategory = nCategory;
    }

    public String getnTitle() {
        return nTitle;
    }

    public void setnTitle(String nTitle) {
        this.nTitle = nTitle;
    }

    public String getnContent() {
        return nContent;
    }

    public void setnContent(String nContent) {
        this.nContent = nContent;
    }

    public Date getnRegdate() {
        return nRegdate;
    }

    public void setnRegdate(Date nRegdate) {
        this.nRegdate = nRegdate;
    }

    public Date getnUpdate() {
        return nUpdate;
    }

    public void setnUpdate(Date nUpdate) {
        this.nUpdate = nUpdate;
    }

    public String getnStatus() {
        return nStatus;
    }

    public void setnStatus(String nStatus) {
        this.nStatus = nStatus;
    }
}
