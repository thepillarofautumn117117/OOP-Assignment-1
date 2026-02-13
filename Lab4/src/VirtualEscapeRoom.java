import java.util.Scanner;

public class VirtualEscapeRoom{
    public static void main(String[] args){

    }
}
class Room{
    String roomName;
    String puzzle;
    String answer;
    boolean isSolved;
    Room(String roomName,String puzzle,String answer){
        this.roomName = roomName;
        this.puzzle = puzzle;
        this.answer = answer;
    }
}
class VirtualEscapePuzzle{
    Room[] listOfRooms;
    Room currentRoom;
    int index;
    VirtualEscapePuzzle(){
        listOfRooms= new Room[3];
    }

    void createRoom(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter room name: ");
        String roomName = input.nextLine();
        System.out.print("Enter puzzle: ");
        String puzzle = input.nextLine();
        System.out.print("Enter answer: ");
        String answer = input.nextLine();
        this.currentRoom = new Room(roomName,puzzle,answer);
        addRoom();

    }
    void addRoom(){
        if(index == 3){
            System.out.println("Invalid! Room does not exist!");
        }
        else{
            listOfRooms[index] = this.currentRoom;
        }
    }
    Room findRoomByName(String s){
        if(index == 0){
            System.out.println("No Rooms exist! No puzzles for you to Solve, Enjoy your day! ");
            return null;
        }
            for(Room r1: listOfRooms){
                if(r1.roomName.equalsIgnoreCase(s)){
                    return r1;
                }
            }
            return null;
    }
    void solvePuzzle(String s1, String s2){


    }
}