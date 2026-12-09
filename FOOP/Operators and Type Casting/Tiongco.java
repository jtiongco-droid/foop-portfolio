public class Tiongco {
    public static void main(String[] args){
        int totalSeconds = 4000;
        int hours = totalSeconds / 3600;
        int leftover = totalSeconds % 3600;
        int minutes = leftover / 60;
        int seconds = leftover % 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        
        int average1 = 85;
        int average2 = 90;
        int average3 = 78;
        double avg = (double) (average1 + average2 + average3) / 3;
        System.out.println("Average of 85, 90, 78 = " + avg);
        
        boolean isEven = (totalSeconds % 2 == 0);
        System.out.println("Is 4000 even? " + isEven);
    }
}