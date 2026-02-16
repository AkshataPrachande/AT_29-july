package constants;

public enum Waits {

    PAGE_LOAD_TIMEOUT(30),
    IMPLICIT_WAIT(40),
    EXPLICIT_WAIT(50),
    ;

    private final int waitValue;

    Waits(int waitValue){
        this.waitValue=waitValue;
    }
      public int getCode(){
        return waitValue;
    }

}
