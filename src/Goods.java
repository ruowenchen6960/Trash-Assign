/*设有一个文化用品小店销售一系列文化品，文化用品信息存储在mySql的一个表goods中，字段（列）有：
商品代码（字符串）、商品名称、供货商、拟售价格、存货数量（整数或长整数）。
试用Mybatis的SQLMaps来设计小店的柜台管理模块*/

//1.编写实体类goods.java来读写该表goods
public class Goods {
    private String goodsCode;//商品代码
    private String goodsName;//商品名称
    private String supplier;//供应商
    private double price;//拟售价格
    private long stock;//存货数量

    //无参构造
    public Goods(){}

    //全参构造
    public  Goods(String goodsCode, String goodsName, String supplier, double price, long stock) {
        this.goodsCode = goodsCode;
        this.goodsName = goodsName;
        this.supplier = supplier;
        this.price = price;
        this.stock = stock;
    }
    //获取与设置
    public String getGoodsCode() {return goodsCode;}
    public void setGoodsCode(String goodsCode) {this.goodsCode = goodsCode;}

    public String getGoodsName() {return goodsName;}
    public void setGoodsName(String goodsName) {this.goodsName = goodsName;}

    public String getSupplier() {return supplier;}
    public void setSupplier(String supplier) {this.supplier = supplier;}

    public double getPrice() {return price;}
    public void setPrice(double price) {this.price = price;}

    public long getStock() {return stock;}
    public void setStock(long stock) {this.stock = stock;}

    @Override
    public String toString() {
        return "Goods{" +
                "goodsCode='" + goodsCode + '\'' +
                ", goodsName='" + goodsName + '\'' +
                ", supplier='" + supplier + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                '}';
    }

}
//我好像不太懂怎么写接口

