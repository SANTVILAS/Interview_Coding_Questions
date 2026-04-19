package module04_Internal_Implementation_Data_Structure;

import java.util.ArrayList;
import java.util.Arrays;

public class Test01_CustomArrayList {


    private int[] data;

    private static int DEFAULT_SIZE=10;

    private int size;

    //  we have declare constructor to initilize instance variable


    public Test01_CustomArrayList() {
       this.data = new int[DEFAULT_SIZE];  //map how to intitialize array
    }

    //need top give implementation of add() method

    public void add(int num){       // add will take some type of parameter

        if(isFull()){
            resize();
        }
        data[size++]=num;         // data[0] , data[1] , data[2] ,size++ , ek se badao size

    }

    public int remove(){
        int removed=data[size--];
        return removed;
    }


    public int get(int index){

        return data[index];
    }

    public int size(){
        return size;
    }

    public void set(int index,int val){
        data[index]=val;
    }







    private void resize() {
        int[] temp = new int[data.length * 2];

        //copy current item into new array
        for(int i=0;i<data.length;i++){
            temp[i] = data[i];
        }
            data = temp;
    }

    private boolean isFull() {
      return size == data.length;
    }

    @Override
    public String toString() {
        return "Test01_CustomArrayList{" +
                "data=" + Arrays.toString(data) +
                ", size=" + size +
                '}';
    }

    public static void main(String[] args) {
      //ArrayList list = new ArrayList();
        Test01_CustomArrayList list= new Test01_CustomArrayList();

        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list);
    }
}
