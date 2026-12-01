package main;

import cube3x3.Axis;
import cube3x3.Cube3x3;
import cube3x3.Facelet;
import static cube3x3.Facelet.B;
import static cube3x3.Facelet.G;
import static cube3x3.Facelet.O;
import static cube3x3.Facelet.R;
import static cube3x3.Facelet.W;
import static cube3x3.Facelet.Y;
import cube3x3.Index;
import cube3x3.Rotation;
import cube3x3.Side;
import java.util.Arrays;
import java.util.EnumMap;

public class NewMain {
    final public static Facelet[][] RYB = {{O, R}, {W, Y}, {G, B}};
    
    public static void toScreen(Facelet[][][][] facelet) {
        System.out.println("         " + Arrays.asList(facelet[1][1][0]));
        System.out.println("         " + Arrays.asList(facelet[1][1][1]));
        System.out.println("         " + Arrays.asList(facelet[1][1][2]));

        for (int row = 0; row < 3; row++) {
            Facelet[] left = new Facelet[3];
            Facelet[] front = new Facelet[3];
            Facelet[] right = new Facelet[3];
            Facelet[] back = new Facelet[3];

            for (int column = 0; column < 3; column++) {
                left[column] = facelet[0][0][column][2 - row];
                front[column] = facelet[2][1][column][2 - row];
                right[column] = facelet[0][1][2 - row][2 - column];
                back[column] = facelet[2][0][2 - row][2 - column];
            }

            System.out.println("" + Arrays.asList(left) + Arrays.asList(front) + Arrays.asList(right) + Arrays.asList(back));
        }

        for (int row = 0; row < 3; row++) {
            Facelet[] down = new Facelet[3];
            
            for (int column = 0; column < 3; column++) {
                down[column] = facelet[1][0][column][2 - row];
            }

            System.out.println("         " + Arrays.asList(down));
        }

        System.out.println("\n");
    }
    
    static Facelet[][][][] getCube(EnumMap<Facelet, Axis>[][][] cubelet) {
        Facelet[][][][] cube = new Facelet[Axis.values().length][Side.values().length][Axis.INDEX.length][Axis.INDEX.length];
        
        for (Index x : Axis.INDEX) {
            for (Index y : Axis.INDEX) {
                for (Index z : x == Index.CENTER && y == Index.CENTER ? Side.values() : Axis.INDEX) {//no 1x1x1
                    Index[] index = {x, y, z};
                    
                    for (Facelet facelet : cubelet[x.getValue()][y.getValue()][z.getValue()].keySet()) {
                        Axis axis = cubelet[x.getValue()][y.getValue()][z.getValue()].get(facelet);
                        Side side = (Side) index[axis.ordinal()];
                        
                        cube[axis.ordinal()][side.ordinal()][index[axis.getVertical(side).ordinal()].getValue()][index[axis.getHorizontal(side).ordinal()].getValue()] = facelet;
                    }
                }
            }
        }
        
        return cube;
    }
    
    public static void main(String[] args) {
        Cube3x3 cube = new Cube3x3(RYB);
        
        toScreen(getCube(cube.cubelet));
        
        cube.rotate(Axis.z, Side.MIN, new Index[] {Side.MIN}, Rotation.CLOCKWISE);
    
        toScreen(getCube(cube.cubelet));
    }
    
}
