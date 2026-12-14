class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[5];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';

    char[] sub2 = new char[5];
    sub2[0] = '4';
    sub2[1] = '3';
    sub2[2] = '1'; 
    sub2[3] = '0';
    sub2[4] = '6';

    print(indexOf('e',sub));
    print(indexOf('3',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }


  String LevelOne(String s){
    String bld="";
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      ascii = (int)ch;
      // Swapping Letters to Numbers
      if(ascii == 97 || ascii == 65){
        ascii = 52
        bld += (char)ascii
      }
      elseif(ascii == 69 || ascii == 101){
        ascii = 51
        bld += (char)ascii
      }
      elseif(ascii == 73 || ascii == 105){
        ascii = 49
        bld += (char)ascii
      }
      elseif(ascii == 79 || ascii == 111){
        ascii = 48
        bld += (char)ascii
      }
      elseif(ascii == 85 || ascii == 117){
        ascii = 56
        bld += (char)ascii
      }
      // Swapping Letters to Numbers
      if(ascii == 52){
        ascii = 97
        bld += (char)ascii
      }
      elseif(ascii == 51){
        ascii = 101
        bld += (char)ascii
      }
      elseif(ascii == 49){
        ascii = 105
        bld += (char)ascii
      }
      elseif(ascii == 48){
        ascii = 111
        bld += (char)ascii
      }
      elseif(ascii == 56){
        ascii = 117
        bld += (char)ascii
      }
      }
    }
  }

  String LevelTwo(String S){
    String bld="";
    char ch ='';
    int index=0;
  }

  String LevelThree(String S){
    String bld="";
    char ch ='';
    int index=0;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}