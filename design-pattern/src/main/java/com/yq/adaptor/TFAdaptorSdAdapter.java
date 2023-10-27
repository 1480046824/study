package com.yq.adaptor;

///**
// * 类适配器模式：适配器类
// */
//public class TFAdaptorSdAdapter extends TFCardAdaptee implements SDCardTarget{
//    /**
//     * 读取TF卡适配SD卡
//     * @return String
//     */
//    public String readForSD(){
//        System.out.println("TFCard Adaptor SDCard");
//        return read();
//    }
//    /**
//     * 给TF卡写入适配SD卡
//     * @param msg
//     */
//    public void wiredForSD(String msg){
//        System.out.println("TFCard Adaptor SDCard:" + msg);
//        wired(msg);
//    }
//}

/**
 * 对象适配器模式：适配器类
 */
public class TFAdaptorSdAdapter implements SDCardTarget {
    private TFCardAdaptee tfCardAdaptee;

    public TFAdaptorSdAdapter(TFCardAdaptee tfCardAdaptee) {
        this.tfCardAdaptee = tfCardAdaptee;
    }

    /**
     * 读取TF卡适配SD卡
     *
     * @return String
     */
    public String readForSD() {
        System.out.println("TFCard Adaptor SDCard");
        return tfCardAdaptee.read();
    }

    /**
     * 给TF卡写入适配SD卡
     *
     * @param msg
     */
    public void wiredForSD(String msg) {
        System.out.println("TFCard Adaptor SDCard:" + msg);
        tfCardAdaptee.wired(msg);
    }
}
