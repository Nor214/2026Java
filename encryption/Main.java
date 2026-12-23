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


  String LevelOne(String message){
    String bld="";
    for(int x=0; x<=message.length()-1; x++){
      char chara = message.charAt(x);
      int ascii = (int)chara;
      // Swapping Letters to Numbers
      if (ascii == 97 || ascii == 65) {
        ascii = 52;
        bld += (char)ascii;      
      } else if (ascii == 69 || ascii == 101) {
        ascii = 51;
        bld += (char)ascii;
      } else if (ascii == 73 || ascii == 105) {
        ascii = 49;
        bld += (char)ascii;
      } else if (ascii == 79 || ascii == 111) {
        ascii = 48;
        bld += (char)ascii;
      } else if (ascii == 85 || ascii == 117) {
        ascii = 56;
        bld += (char)ascii;
      } else {
        bld += "error";
      }
      // Swapping Letters to Numbers
      if (ascii == 52) {
        ascii = 97;
        bld += (char)ascii;
      } else if (ascii == 51) {
        ascii = 101;
        bld += (char)ascii;
      } else if (ascii == 49) {
        ascii = 105;
        bld += (char)ascii;
      } else if (ascii == 48) {
        ascii = 111;
        bld += (char)ascii;
      } else if (ascii == 56) {
        ascii = 117;
        bld += (char)ascii;
      } else {
        bld += "error";
      }
      bld += message.charAt(x);
      return bld;  
    }
  }

  String LevelTwo(String message2){
    String bld="";
    char[] DLowercase = {'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
    char[] DUppercase = {'A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
    char[] DNumeros = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    char[] DNumSym = {'!', '@', '#', '$', '%', '^', '&', '*', '(', ')'};
    char[] DOther = {'-', '_', '=', '+', '[', '{', ']', '}', '|', ';', ':', ',', '<', '.', '>', '/', '?'};
    String[] Lowercase = {"61","62","63","64","65","66","67","68","69","6a","6b","6c","6d","6e","6f","70","71","72","73","74","75","76","77","78","79","7a"};
    String[] Uppercase = {"41","42","43","44","45","46","47","48","49","4a","4b","4c","4d","4e","4f","50","51","52","53","54","55","56","57","58","59","5a"};
    String[] Numeros = {"30", "31", "32", "33", "34", "35", "36", "37", "38", "39"};
    String[] NumSym = {"21", "40", "23" , "24", "25", "5e", "26", "2a", "28", "29"};
    String[] Other = {"2d", "5f", "3d", "2b", "5b", "7b", "5d", "7d", "5c", "7c", "3b", "3a", "27", "22", "2c", "3c", "2e", "3e", "2f", "3f"};
    for(int x=0; x<=message2.length()-1; x++){
      for(int y=0; y<=DLowercase.length-1; y++){
        if(message2.charAt(x) == DLowercase[y]){
        bld += Lowercase[y];
        }
      }
      for(int y=0; y<=DUppercase.length-1; y++){
        if(message2.charAt(x) == DUppercase[y]){
        bld += Uppercase[y];
        }
      } 
      for(int y=0; y<=DUppercase.length-1; y++){
        if(message2.charAt(x) == DNumeros[y]){
        bld += DNumeros[y];
        }
      }    
      for(int y=0; y<=DUppercase.length-1; y++){
        if(message2.charAt(x) == DNumSym[y]){
        bld += DNumSym[y];
        }
      } 
      for(int y=0; y<=DUppercase.length-1; y++){
        if(message2.charAt(x) == DOther[y]){
        bld += Other[y];
        }
      }
      return bld;        
    }
  }

  String LevelThree(String message3){
    int MLength = message3.length();
    for(int x=0; x<=message3.length()-1; x+=4){
      int check = Mlength % 4;
      bld += "/u" + message3.substring(x, x+4);
      if (message3 % 4 == 1){
        bld += message3.substring(message3.length()-1);
      } else {
        bld += "";
      }
      return bld;
    }
  } 

  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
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