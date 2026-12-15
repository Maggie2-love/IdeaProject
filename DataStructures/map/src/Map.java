public class Map {
    private int[] keys = new int[10];
    private String[] values = new String[10];
    private int count = 0;

    public boolean isEmpty(){
        return count == 0;
}

    public void put(int key, String value) {
        for(int index = 0; index < count; index++){
            if(keys[index] == key){
                values[index] = value;
                return;
            }
        }
        if (count == keys.length){
            increaseCapacity();
        }
        keys[count] = key;
        values[count] = value;
        count++;
    }

    private void increaseCapacity() {
        int[] newKeys = new int[keys.length * 2];
        String[] newValues = new String[values.length * 2];
        for (int index = 0; index < keys.length; index++) {
            newKeys[index] = keys[index];
            newValues[index] = values[index];
        }
        keys = newKeys;
        values = newValues;
    }

    public int size() {
        return count;
        
    }

    public String get(int key) {
        for(int index = 0; index < count; index++){
            if(keys[index] == key){
                return values[index];
            }
        }
        return null;
    }

    public void remove(int key) {
      for(int index = 0; index < count; index++){
          if(keys[index] == key){

              for(int i = index; i < count - 1; i++){
                  keys[i+1] = keys[i];
                  values[i+1] = values[i];
              }
              count--;
              keys[count] = keys[0];
              values[count] = values[0];
              return;
          }
      }
    }

    public boolean containsKey(int key) {
        for(int index = 0; index < count; index++) {
            if (keys[index] == key) {
                return true;
            }
        }
            return false;
        }

    public boolean containsValue(String value) {
        for(int index = 0; index < count; index++){
            if(values[index] == value){
                return true;
            }
        }
        return false;
    }

    public void clear() {
        keys = new int[10];
        values = new String[10];
        count = 0;
    }
}

