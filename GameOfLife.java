import java.util.concurrent.TimeUnit;

public class GameOfLife{
    private static final int xGridScale = 100;
    private static final int yGridScale = 100;
    private static final Cell[][] grid = new Cell[xGridScale][yGridScale];
    
    public static void main(String[] args) {
        init();
        for(int i = 1; i <= 10000; i++){
            spacer();
            printGrid();
            countAliveCellsInProximity();
            gridCycle();
            try{
                TimeUnit.MILLISECONDS.sleep(50);
            } catch (Exception e){
            }
        }

        

    }

    // Spielfeld init
    public static void init(){
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[x].length; y++){
                grid[x][y] = new Cell(x, y, Math.random() > 0.5);
            }
        }
    }

    public static void printGrid(){
        String outputString = "";
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[x].length; y++){
                outputString += grid[x][y].printCell();
            }
            outputString += "\n";
        }
        System.out.println(outputString);
    }

    public static void printGridValue(){
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[x].length; y++){
                grid[x][y].printCellValue();
            }
            System.out.println();
        }
    }

    public static void gridCycle(){
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[x].length; y++){
                grid[x][y].cellCylce();
            }
        }
    }

    /*
        Loopt durch alle Cells, weißt Anzahl der lebendigen Zellen, im Umkreis, der aktueller Cell zu
     */
    public static void countAliveCellsInProximity(){
        for(int x = 0; x < grid.length; x++){
            for(int y = 0; y < grid[x].length; y++){
                grid[x][y].setAliveCellsInProximity(getAliveCellsInProximity(x,y));
            }
        }
    }

    /* 
        Lebendige Zellen zählen
        zu betrachtendes grid
        1.1  1.2  1.3   
        2.1 <2.2> 2.3
        3.1  3.2  3.3

        x-1.y-1 x-0.y-1 x+1.y-1
        x-1.y-0 <<x.y>> x+1.y-0
        x-1.y+1 x-0.y+1 x+1.y+1
    */
    public static int getAliveCellsInProximity(int xCoordinate, int yCoordinate){
        // Counter
        int aliveCellsInProximity = 0;
        int edgeCells = 0;
        
        // Zelle 1.1 (x-1.y-1)
        try{
            if(grid[xCoordinate - 1][yCoordinate - 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 1.2 (x-0.y-1)
        try{
            if(grid[xCoordinate][yCoordinate - 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 1.3 (x+1.y-1)
        try{
            if(grid[xCoordinate + 1][yCoordinate - 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 2.1 (x-1.y-0)
        try{
            if(grid[xCoordinate - 1][yCoordinate].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }

        // Zelle 2.2 (x.y | ursprungs Zelle, nicht notwendig)

        // Zelle 2.3 (x+1.y-0)
        try{
            if(grid[xCoordinate + 1][yCoordinate].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 3.1 (x-1.y+1)
        try{
            if(grid[xCoordinate - 1][yCoordinate + 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 3.2 (x-0.y+1)
        try{
            if(grid[xCoordinate][yCoordinate + 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        // Zelle 3.1 (x+1.y+1)
        try{
            if(grid[xCoordinate + 1][yCoordinate + 1].getIsAlive()){
                aliveCellsInProximity++;
            }
        } catch (ArrayIndexOutOfBoundsException e){
            edgeCells++;
        }
        
        return aliveCellsInProximity /*+ (int) (edgeCells * 0.5)*/;
    }
    
    public static void spacer(){
        for (int i = 0; i < 10; i++) {
            System.out.println("\n");
        }
    }
}


/* 
    1. Geburt
        Tote Zelle hat exakt 3 lebendige Zellen im Umkreis von 1 -> geburt
    2. Überlebnen
        2/3 Nachbarnzellen -> Überleben
    3. Tot
        1-2 oder 4+ -> Tot
 */ 