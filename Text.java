public class Text {
    public static void  main(){
        //1  for循环和c语言一样
        //2 while和c一样
        //3 do while和c一样
        //break一般是作用于最近的循环，但可以通过标签来指定，JAVA中是可以给代码加标签的,比如下面
        outer:for(int k=0;k<10;k++){
            System.out.println("kjk");
            for(int j=0;j<10;j++){
                break outer;//这样就可以在嵌套中直接跳出最外层循环
            }
        }

    }
}
    }
}
