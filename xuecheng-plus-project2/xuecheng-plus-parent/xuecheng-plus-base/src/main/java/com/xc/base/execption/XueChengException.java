package com.xc.base.execption;

import com.sun.xml.internal.ws.encoding.soap.SerializerConstants;

import java.io.Serializable;

/**
 * @CLassName :   XueChengException
 * @description :  学成在线项目异常类
 * @Date :  2023/12/7 18:05
 * @Created BxSmecta
 */
public class XueChengException extends RuntimeException {
    private static final long serialVersionUID = 5565760508056698922L;

    private String errMessage;

    public XueChengException() {
        super();
    }

    public XueChengException(String errMessage) {
        super(errMessage);
        this.errMessage = errMessage;
    }

    public String getErrMessage() {
        return errMessage;
    }

    public static void cast(CommonError commonError) {
        throw new XueChengException(commonError.getErrMessage());
    }

    public static void cast(String errMessage) {
        throw new XueChengException(errMessage);
    }

}
