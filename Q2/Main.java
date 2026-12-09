//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

        MovablePoint mov1 = new MovablePoint(5,7,10,20);
        System.out.println("the original place: " + mov1);
        System.out.println();


        mov1.moveUp();
        System.out.println("move up    " +  mov1);


        mov1.moveRight();
        System.out.println("move right " +mov1.toString());

        mov1.moveDown();
        System.out.println("move down  "+mov1);

        mov1.moveLeft();
        System.out.println("move left  "+mov1.toString());







}
