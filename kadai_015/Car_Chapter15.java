package kadai_015;

public class Car_Chapter15 {
    // フィールド
    private int gear = 1;    // 1速から5速のギアを表す（初期値1）
    private int speed = 10;  // ギアチェンジ後の速度（初期値10）

    // ギアを変更して速度を変えるメソッド
    public void changeGear(int afterGear) {
    	
    	// 変更前のギアを保存
    	int beforegear = this.gear;
    	
        // ギアを変更
        this.gear = afterGear;

        // ギアに応じた速度を設定
        switch (afterGear) {
            case 1 -> speed = 10;
            
            case 2 -> speed = 20;
            
            case 3 -> speed = 30;
            
            case 4 -> speed = 40;
            
            case 5 -> speed = 50;
            
            default -> speed = 10; // 上記以外のギアの場合は10km
        }

        // ギアチェンジの結果を表示
        System.out.println("ギア" + beforegear + "から" + afterGear + "に切り替えました");
    }

    // ギアチェンジ後の速度を表示するメソッド
    public void run() {
        System.out.println("速度は時速" + speed + "kmです");
    }
}
