package view;

import fila.FilaInt;

public class Simulacao {
    public static void main(String[] args) {
        System.out.println("EXERCÍCIO 1(a) - Fila Dinâmica");
        FilaInt f = new FilaInt();
        for (int i=0;i<10;i++) {
            if (i % 2 == 0) {
                f.insert(i*i);
                System.out.println("i="+i+" -> Insert("+(i*i)+")");
            } else {
                if (i <= 5) {
                    f.insert(i);
                    System.out.println("i="+i+" -> Insert("+i+")");
                } else {
                    int x = f.remove();
                    System.out.println("i="+i+" -> Remove() = "+x);
                }
            }
            System.out.println("List(): "+ f.list());
        }
        System.out.println("Size() = "+ f.size());

        System.out.println();
        System.out.println("EXERCÍCIO 1(b) - Fila Dinâmica");
        FilaInt g = new FilaInt();
        for (int i=100;i<115;i++) {
            if (g.isEmpty()) {
                g.insert(i+100);
                System.out.println("i="+i+" -> Insert("+(i+100)+") [isEmpty]");
            } else {
                if (g.size() <= 4) {
                    g.insert(i+50);
                    System.out.println("i="+i+" -> Insert("+(i+50)+") [size<=4]");
                } else {
                    int x = g.remove();
                    System.out.println("i="+i+" -> Remove() = "+x+" [size>4]");
                }
            }
            System.out.println("List(): "+ g.list());
        }
        System.out.println("Size() = "+ g.size());
    }
}