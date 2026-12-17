import java.util.Scanner;

public class Main {
    
	public static void main(String[] args) {
	    
	//Creating Scanner io Object name for input
        Scanner io = new Scanner(System.in);
        
    //Prompt user for their Top Five Favorite Objects
        System.out.print("Enter your first favorite object:");
        String obj1 = io.nextLine();
        
        System.out.print("Enter your second favorite object:");
        String obj2 = io.nextLine();
        
        System.out.print("Enter your third favorite object:");
        String obj3 = io.nextLine();
        
        System.out.print("Enter your fourth favorite object:");
        String obj4 = io.nextLine();
        
        System.out.print("Enter your fifth favorite object:");
        String obj5 = io.nextLine();
        
    //Prompt user for their Three hobbies or interest  
        System.out.print("Enter your first hobby or interest:");
        String hobby1 = io.nextLine();
        
        System.out.print("Enter your second hobby or interest:");
        String hobby2 = io.nextLine();
        
        System.out.print("Enter your third hobby or interest:");
        String hobby3 = io.nextLine();
        
    //Displaying my name and favorites.
        System.out.println("============================================ MY FAVORITES ==========================================================");
        System.out.println();
        
        String name = "Steven Payapaya";
        String text = "My favorites.";
        System.out.println("Hello, I am " + name + " and this is " + text + ".");
        System.out.println();
        
        
    // Displaying Top five favorite objects and three hobbies and interests and constructing the narrative
        System.out.println("My first favorite object is " + obj1 + " because they are comfortable and cozy, perfect for any weather. They keep me warm during cold days and feel soft on my skin. The hood adds extra protection from wind and rain when I need it. Hoodies are also stylish and easy to match with any outfit. Most of all, they make me feel relaxed and confident wherever I go.");
        
        System.out.println("My second favorite object is " + obj2 + " because they are stylish and iconic. They feel comfortable and great for walking or playing sports. The quality is durable, so they last a long time. I also love how they make me feel confident and stand out. Most of all, they connect me to basketball culture and Michael Jordan’s legacy.");
        
        System.out.println("My third favorite object is " + obj3 + " because they are comfortable and easy to wear. They let me move freely, whether I’m exercising or just relaxing. The soft fabric feels good on my skin and keeps me warm. They also look stylish and can match different outfits. Most of all, they make me feel comfortable and confident wherever I go.");
        
        System.out.println("My fourth favorite object is " + obj4 + " because they are fast, powerful, and upgradeable. They have big screens and stay cool for heavy tasks. Perfect for gaming, video editing, work, and programming. They are more reliable than laptops. Most of all, they last longer.");
        
        System.out.println("And last but not the least, my fifth favorite object is " + obj5 + " because they teach me new things and help me grow. The Bible is my favorite because it gives me wisdom, guidance, and hope. Reading it strengthens my faith and helps me through tough times. Books also let me explore different stories and ideas. Most of all, they bring me peace and inspiration every day.");
        System.out.println();

        System.out.println("To my first hobby or interest, it is " + hobby1 + " because it helps me stay strong and healthy. Working out makes me feel energized and confident. It’s a great way to relieve stress and clear my mind. I also enjoy seeing progress and getting better over time. Most of all, the gym keeps me motivated and disciplined every day.");
        
        System.out.println("My second hobby or interest is " + hobby2 + " because it helps me learn new things. It also relaxes my mind and takes me to different worlds. Reading improves my thinking and makes me more creative. It gives me wisdom and inspiration, especially when I read the Bible. Most of all, it makes me happy and keeps me growing.");
        
        System.out.println("And lastly, my third hobby or interest is " + hobby3 + " because it keeps me strong and fit. It helps me release stress and feel more confident. The training improves my focus and discipline. It’s also a fun way to learn self-defense. Most of all, kickboxing makes me feel powerful and alive.");
        
        System.out.println();
        System.out.println("=================================================== END ============================================================");
      
        io.close();  // Closing the scanner io Object 

        
	}	
}
