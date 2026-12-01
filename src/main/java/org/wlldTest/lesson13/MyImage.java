package org.wlldTest.lesson13;

public class MyImage {
    private String url;//图片地址
    private int x;//左上角x坐标
    private int y;//左上角y
    private int size;//图像框宽高
    private int typeID;//分配的类别id

    public int getTypeID() {
        return typeID;
    }

    public void setTypeID(int typeID) {
        this.typeID = typeID;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}

// 4168fd
