package cube3x3;

import java.util.EnumMap;

final public class Cube3x3 {
    final private static Axis[][][][] AXIS = {{{{Axis.x, Axis.y, Axis.z}, {Axis.x, Axis.y}}, {{Axis.x, Axis.z}, {Axis.x}}}, {{{Axis.y, Axis.z}, {Axis.y}}, {{Axis.z}}}};

    final public EnumMap<Facelet, Axis>[][][] cubelet = new EnumMap[Axis.INDEX.length][Axis.INDEX.length][Axis.INDEX.length];
    
    public Cube3x3(Facelet[][] facelet) {
        for (Index x : Axis.INDEX) {
            for (Index y : Axis.INDEX) {
                for (Index z : x == Index.CENTER && y == Index.CENTER ? Side.values() : Axis.INDEX) {//no 1x1x1
                    Index[] index = {x, y, z};
         
                    cubelet[x.getValue()][y.getValue()][z.getValue()] = new EnumMap(Facelet.class);
                    
                    for (Axis axis : AXIS[x.getValue() % 2][y.getValue() % 2][z.getValue() % 2]) {
                        cubelet[x.getValue()][y.getValue()][z.getValue()].put(facelet[axis.ordinal()][((Side) index[axis.ordinal()]).ordinal()], axis);
                    }
                }
            }
        }
    }
    
    public void rotate(Axis axis, Side side, Index[] layers, Rotation rotation) {
        Axis vertical = axis.getVertical(side);
        Axis horizontal = axis.getHorizontal(side);
        
        Index[] index = new Index[Axis.values().length];

        for (Index layer : layers) {        
            index[axis.ordinal()] = layer;

            EnumMap<Facelet, Axis>[][] cubelet = new EnumMap[Axis.INDEX.length][Axis.INDEX.length];

            for (Index row : Axis.INDEX) {
                for (Index column : row == Index.CENTER ? Side.values() : Axis.INDEX) {//no 1x1
                    index[vertical.ordinal()] = row;
                    index[horizontal.ordinal()] = column;

                    cubelet[row.getValue()][column.getValue()] = this.cubelet[index[Axis.x.ordinal()].getValue()][index[Axis.y.ordinal()].getValue()][index[Axis.z.ordinal()].getValue()];
                }
            }

            for (Index row : Axis.INDEX) {
                for (Index column : row == Index.CENTER ? Side.values() : Axis.INDEX) {//no 1x1
                    for (Facelet facelet : cubelet[row.getValue()][column.getValue()].keySet()) {
                        if (cubelet[row.getValue()][column.getValue()].get(facelet) == vertical) {
                            cubelet[row.getValue()][column.getValue()].put(facelet, horizontal);
                        } else if (cubelet[row.getValue()][column.getValue()].get(facelet) == horizontal) {
                            cubelet[row.getValue()][column.getValue()].put(facelet, vertical);
                        }
                    }

                    index[horizontal.ordinal()] = rotation.getColumn(row);
                    index[vertical.ordinal()] = rotation.getRow(column);

                    this.cubelet[index[Axis.x.ordinal()].getValue()][index[Axis.y.ordinal()].getValue()][index[Axis.z.ordinal()].getValue()] = cubelet[row.getValue()][column.getValue()];
                }
            }
        }    
    }
}
