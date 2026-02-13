public class  Main{
public static void main (String[] args){//相当于主函数
    System.out.println("Hello world");//打印
    int a;//定义变量int类型a
    a=888;
    final int b=999;//加上final表示b为常量只可以付一次值
    System.out.println(a);
    System.out.println(b);
    long s=922337203685477580L;//这是long类型的最大值整型数字一般默认为int类型加上L表示这是long类型的数据
    int c=100_00_00;//很长的数可以用下划线隔开
    System.out.println(s);
    System.out.println(c);
    int r=0xA; //也可以用16进制或8进制来表示值,16进制以0x开头，8进制以0开头
    System.out.println(r);
    int x=01;
    System.out.println(x);
    var i=1.5;//var可以自动类型推断，小数double，整数int
    String m="abc";String v="jj";
    String N=m+v;
    {
        //创建自由代码块
        int ls=6;//此时这个变量的作用域只在花括号这个代码块里
        System.out.println(ls);
    }
    if(x==01){
        System.out.println("yes");
    }
    else{
        System.out.println("n0");
    }
    //新版switch语句，老板与c一样
    int score=9;
    //直接让grade,接收switch的结果
    char grade=switch(score) {
        case 10, 9 -> 'A';//case后直接用->来指定返回结果，当存在多个匹配条件是用逗号隔开
        case 8 -> 'B';
        case 6, 7 -> 'C';
        default -> 'D';
    };//后面要加;
    System.out.println("学生等级为:" + grade);
}
        }