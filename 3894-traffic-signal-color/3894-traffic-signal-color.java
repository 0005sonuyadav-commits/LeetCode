class Solution {
    public String trafficSignal(int timer) {
        String currstate = "";

        if(timer==0){
            currstate = "Green";
            
        }else if(timer==30){
            currstate = "Orange";
            
        }else if(timer >= 30 && timer<=90){
            currstate = "Red";
           
        }else{
            currstate = "Invalid";
            
        }

        return currstate;



        // if(timer==0){
        //     System.out.println("Green");

        // }else if(timer==30){
        //     System.out.println("Orange");
        // }else if(timer >=30 && timer<=90){
        //     System.out.println("Red");
        // }else{
        //     System.out.println("Invalid");
        // }
    }
}