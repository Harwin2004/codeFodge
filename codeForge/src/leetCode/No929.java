package leetCode;

import java.util.Arrays;

public class No929 {
	public static void main(String[] args) {
		String email[] = {"fg.r.u.uzj+o.pw@kziczvh.com","r.cyo.g+d.h+b.ja@tgsg.z.com","fg.r.u.uzj+o.f.d@kziczvh.com","r.cyo.g+ng.r.iq@tgsg.z.com","fg.r.u.uzj+lp.k@kziczvh.com","r.cyo.g+n.h.e+n.g@tgsg.z.com","fg.r.u.uzj+k+p.j@kziczvh.com","fg.r.u.uzj+w.y+b@kziczvh.com","r.cyo.g+x+d.c+f.t@tgsg.z.com","r.cyo.g+x+t.y.l.i@tgsg.z.com","r.cyo.g+brxxi@tgsg.z.com","r.cyo.g+z+dr.k.u@tgsg.z.com","r.cyo.g+d+l.c.n+g@tgsg.z.com","fg.r.u.uzj+vq.o@kziczvh.com","fg.r.u.uzj+uzq@kziczvh.com","fg.r.u.uzj+mvz@kziczvh.com","fg.r.u.uzj+taj@kziczvh.com","fg.r.u.uzj+fek@kziczvh.com"};
		int count = 0;
		for(String mail : email) {
			String str[] = mail.split("@");
			if(str.length != 2) continue;
			str[0] = str[0].replaceAll("[.]", "");
			if(str[0].contains("+")) str[0] = str[0].substring(0,str[0].indexOf("+"));
			if(str[0].isEmpty() || str[1].isEmpty()) continue ;
			if(!str[1].endsWith(".com")) continue;
			if(str[1].indexOf(".") == 0 || str[1].indexOf(".") != str[1].length()-4)  continue;
			System.out.println(Arrays.toString(str));
            count++;
		}
		System.out.println(count);
		
//		for(String s : email) {
//			System.out.println(s);
//		}
	}
}
//sucessfu;;