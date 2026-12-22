//score >35  -- > video game
//score >60 ---> iphone
//score >90 ---> macbook pro

package practicequestions1;
public class elseif {
	public static void main(String[] args) {
	int score=34;
	if(score>35 && score<=60) {
		System.out.println(" video game");
	}else if(score>60 && score<90) {
		System.out.println("iphone");
	}else if(score>90) {
		System.out.println("macbook");
	}else {
		System.out.println("failed");
	}
	}

}
