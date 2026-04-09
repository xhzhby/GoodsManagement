package com.dr.start;
import com.dr.pojo.Goods;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    //增删改查都围绕这个集合进行操作
   static ArrayList<Goods> list=new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

   //静态代码块中准备测试数据
    static{
        list.add(new Goods("001","蓝莓",40,"水果"));
        list.add(new Goods("002","蛋糕",120,"甜品"));
        list.add(new Goods("002","火鸡面",15,"小吃"));
   }

    public static void main(String[] args) {
        while (true) {
            System.out.println("----------欢迎使用商品管理系统----------");
            System.out.println("1.添加商品");
            System.out.println("2.删除商品");
            System.out.println("3.修改商品");
            System.out.println("4.查询全部商品");
            System.out.println("5.查询指定商品");
            System.out.println("6.退出系统");
            System.out.println("--------------------------------------");
            System.out.println("请输入您的选择：");

            String choice=sc.next();
            switch (choice){
                case "1":
                    //System.out.println("添加商品");
                    addGoods();
                    break;
                case "2":
                    //System.out.println("删除商品");
                    deleteGoodsById();
                    break;
                case "3":
                    //System.out.println("修改商品");
                    updateGoodsById();
                    break;

                case "4":
                    //System.out.println("查询全部商品");
                    queryAllGoods();//创建一个方法，展示所有商品信息
                    break;

                case "5":
                    //System.out.println("查询单个商品");
                    queryGoodsById();
                    break;

                case "6":
                    System.out.println("退出系统");
                    System.exit(0);//0表示正常终止，其余表示异常终止
                    break;

                default:
                    System.out.println("输入错误，请重新输入");
                    break;
            }
        }


    }

    /**
     * 添加商品到集合
     */
    private static void addGoods() {
        System.out.println("请输入商品编号：");
        String id=sc.next();
        //确保id的唯一性
        while(getIndex(id)!=-1){
            System.out.println("编号已存在，请重新输入");
            id=sc.next();
        }
        System.out.println("请输入商品名称：");
        String name=sc.next();
        System.out.println("请输入商品价格：");
        double price=sc.nextDouble();
        System.out.println("请输入商品描述：");
        String desc=sc.next();
        Goods goods=new Goods(id,name,price,desc);
        list.add(goods);
        System.out.println("添加成功");
    }

    /**
     * 根据id查询单个商品
     */
    private static void queryGoodsById() {
        System.out.println("请输入要查询的商品编号：");
        String id=sc.next();
        int index = getIndex(id);
        if(index==-1){
            System.out.println("您输入的商品编号不存在，请检查");
        }
        else{
            System.out.println("查询到的商品信息为：");
            Goods goods = list.get(index);
            System.out.println(goods);
        }

    }

    /**
     * 修改商品
     */
    private static void updateGoodsById() {
        System.out.println("请输入要修改的商品编号：");
        String id=sc.next();
        int index = getIndex(id);
        if(index==-1){
            System.out.println("您输入的商品编号不存在，请检查");
        }
        else{
            System.out.println("请输入要修改的商品名称：");
            String name= sc.next();
            System.out.println("请输入要修改的商品价格：");
            double price= sc.nextDouble();
            System.out.println("请输入要修改的商品描述：");
            String desc= sc.next();
            Goods goods=new Goods(id,name,price,desc);
            list.set(index,goods);
            System.out.println("修改成功");

        }

    }

    /**
     * 根据商品编号，删除集合中商品对象
     */
    private static void deleteGoodsById() {
        System.out.println("请输入要删除的商品编号：");
        String id=sc.next();
        //调用getIndex方法，获取id在集合中的索引
        int index = getIndex(id);

        if(index==-1){
            System.out.println("您输入的商品号码不存在，请检查");
        }
        else{
            //商品号码存在，根据索引做删除
            list.remove(index);
            System.out.println("删除成功");
        }
    }

    /**
     * 查看所有商品信息
     */
    private static void queryAllGoods() {
        System.out.println("商品信息如下：");
        for (int i = 0; i < list.size(); i++) {
            Goods goods = list.get(i);
            System.out.println(goods);

        }
    }

    /**
     *根据商品编号，查找该商品在集合中的索引位置
     */
    public static int getIndex(String id){
        //遍历集合，获取每一个商品对象
        for (int i = 0; i < list.size(); i++) {
            Goods goods = list.get(i);
            //从商品对象中获取编号，和要查找的编号进行比对
            if(goods.getId().equals(id)){
                //返回正确的索引
                return i;
            }
        }
        //如果没找到 返回-1标记
        return -1;
    }
}
