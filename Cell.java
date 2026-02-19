public class Cell {
    private boolean isAlive;
    private final int xCoordinate;
    private final int yCoordinate;
    private int aliveCellsInProximity;
    
    public Cell(int xCoordinate, int yCoordinate, boolean isAlive){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.isAlive = isAlive;
    }
    
    public void cellCylce(){
        if (this.isAlive) {
            if(this.aliveCellsInProximity == 3 || this.aliveCellsInProximity == 2){
                this.isAlive = true;
            }
            if(this.aliveCellsInProximity < 2 || this.aliveCellsInProximity > 3) {
                this.isAlive = false;
            }
        } else {
            if(this.aliveCellsInProximity == 3){
                this.isAlive = true;
            }
        }
        
    }
    
    public boolean getIsAlive() {
        return this.isAlive;
    }

    public String printCell(){
        return (this.isAlive ? "🟩" : "⬜️");
    }

    public void printCellValue(){
        System.out.print(aliveCellsInProximity + " ");
    }

    public void setAliveCellsInProximity(int aliveCellsInProximity){
        this.aliveCellsInProximity = aliveCellsInProximity;
    }
}