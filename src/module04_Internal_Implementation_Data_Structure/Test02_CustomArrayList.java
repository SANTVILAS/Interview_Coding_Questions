package module04_Internal_Implementation_Data_Structure;

public class Test02_CustomArrayList {

// there should be intution arraylist is internally implemented using array so that is why we have taken array

    //input paarmeter function ka depend krega ki hum add kr rhe toh num , get and set or remove toh index

    int arr[];
     int size;


    Test02_CustomArrayList() {
       arr = new int[size];
       size =0;
    }

    public void add(int num){
        if(size==arr.length){
            resize();
        }else{
            arr[size] = num;
            size++;
        }
    }


    public void get(int index){
        if(index>=size){
            throw new IndexOutOfBoundsException();
        }else{
            System.out.println(arr[index]);
            //return arr[index]
        }
    }


    public void resize(){
        //ek naya array banao jiska size double ho
        //purana array ke elements ko naya array me copy karo
        //naya array ko purana array ke reference me daal do
        int newArr[] = new int[arr.length*2];
        for(int i=0;i<arr.length;i++){
              newArr[i]=arr[i];

        }
        arr = newArr;
    }


    //size method
    public int size(){
        return size;
    }

    //remove method
    //ye method element ko remove karega aur uske baad ke elements ko left shift karega
    public void remove(int index){
         if(index>=size){
            throw new IndexOutOfBoundsException();
         }else {
             //yahan hum left shift karenge elements ko
                for (int i = index; i < size - 1; i++) {
                    arr[i] = arr[i + 1];
                }
                size--;
         }
    }

    public void set(int index,int num){
        if(index>=size){
            throw new IndexOutOfBoundsException();
        }else{
         /*   int oldValue = arr[index];
            arr[index] = num;
            return oldValue;*/

            arr[index] = num;
        }

    }

    public static void main(String[] args) {
        Test02_CustomArrayList list = new Test02_CustomArrayList();

    }

}
