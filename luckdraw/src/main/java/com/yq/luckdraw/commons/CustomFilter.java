package com.yq.luckdraw.commons;

import lombok.extern.slf4j.Slf4j;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 *	<p>创建可重复读request流原理：这个自定义的类RepeatedlyReadRequestWrapper会将HttpServletRequest包装成一个可重复读的请求体流。在这个类内部，首先从原始的HttpServletRequest中获取到请求体内容，然后将其保存在一个成员变量requestBody中。
 *	通过重写getInputStream()方法，可以将requestBody的内容转换成一个新的ServletInputStream对象。该ServletInputStream对象在每次读取时都从requestBody中读取数据，实现了对请求体内容的多次读取操作。
 *	这样，在后续的处理过程中，通过使用CustomRequestWrapper传递给后续的Filter或Servlet，就可以多次读取请求体内容，而不会受到原始HttpServletRequest中请求体只能读取一次的限制。
 * 	</p>
 * 	<p>使用ContentCachingRequestWrapper类，它是Spring框架提供的一个用于缓存请求内容的包装类。这个类可以让你在多次访问请求内容</p>
 *  <p> response中的数据原理：ResponseWrapper会将HttpServletResponse中的数据获取并重新写回到response </p>
 * @Classname CustomFilter
 * @Description 构建可重复读request和获取response中的数据
 * @Date 2023/11/14 16:30
 * @Created by Administrator
 */
@Slf4j
//@WebFilter(urlPatterns = "/*")
public class CustomFilter implements Filter {
    private ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        // 包装request和response
        RepeatedlyReadRequestWrapper requestWrapper = new RepeatedlyReadRequestWrapper((HttpServletRequest) request);
//        ContentCachingRequestWrapper requestWrapper = new ContentCachingRequestWrapper((HttpServletRequest) request);
        ResponseWrapper responseWrapper = new ResponseWrapper((HttpServletResponse) response);
        // 获取request的相关数据
        log.debug("请求URL : " + requestWrapper.getRequestURL().toString());
        log.debug("请求参数 : " + requestWrapper.getBody());
//        log.debug("请求参数 : " + new String(requestWrapper.getContentAsByteArray(), requestWrapper.getCharacterEncoding()));
        threadLocal.set(System.currentTimeMillis());
        chain.doFilter(request, responseWrapper);
        //获取response的相关数据
        log.debug("响应数据 : " + new String(responseWrapper.getContent(), "UTF-8"));
        log.debug("请求处理时间 : " + (System.currentTimeMillis() - threadLocal.get()) + "ms");
        // 在得到响应的数据之后，response的输出流中就无可用的数据，所以需要巴数据放回去
        ServletOutputStream outputStream = response.getOutputStream();
        outputStream.write(responseWrapper.getContent());
        outputStream.flush();
        outputStream.close();
    }

    @Override
    public void destroy() {
    }
}

//构建可重复读request
class RepeatedlyReadRequestWrapper extends HttpServletRequestWrapper {

    private final String body;

    /**
     *
     * @param request
     */
    public RepeatedlyReadRequestWrapper(HttpServletRequest request) throws IOException{
        super(request);
        StringBuilder sb = new StringBuilder();
        InputStream ins = request.getInputStream();
        BufferedReader isr = null;
        try{
            if(ins != null){
                isr = new BufferedReader(new InputStreamReader(ins));
                char[] charBuffer = new char[128];
                int readCount;
                while((readCount = isr.read(charBuffer)) != -1){
                    sb.append(charBuffer,0,readCount);
                }
            }
        }catch (IOException e){
            throw e;
        }finally {
            if(isr != null) {
                isr.close();
            }
        }

        sb.toString();
        body = sb.toString();
    }

    @Override
    public BufferedReader getReader() {
        return new BufferedReader(new InputStreamReader(this.getInputStream()));
    }

    @Override
    public ServletInputStream getInputStream() {
        final ByteArrayInputStream byteArrayIns = new ByteArrayInputStream(body.getBytes());
        ServletInputStream servletIns = new ServletInputStream() {
            @Override
            public boolean isFinished() {
                return false;
            }

            @Override
            public boolean isReady() {
                return false;
            }

            @Override
            public void setReadListener(ReadListener readListener) {

            }

            @Override
            public int read() {
                return byteArrayIns.read();
            }
        };
        return  servletIns;
    }
    public String getBody() {
        // 请求中的数据
        return this.body;
    }
}

//获取response中的数据
class ResponseWrapper extends HttpServletResponseWrapper {
    private ByteArrayOutputStream byteArrayOutputStream;
    private ServletOutputStream servletOutputStream;

    /**
     * Constructs a response adaptor wrapping the given response.
     *
     * @param response The response to be wrapped
     * @throws IllegalArgumentException if the response is null
     */
    public ResponseWrapper(HttpServletResponse response) throws IOException {
        super(response);
        byteArrayOutputStream = new ByteArrayOutputStream();
        servletOutputStream = new MyServletOutputStream(byteArrayOutputStream);
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        return servletOutputStream;
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        return new PrintWriter(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8));
    }

    @Override
    public void flushBuffer() {
        if (servletOutputStream != null) {
            try {
                servletOutputStream.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public byte[] getContent() {
        flushBuffer();
        // response中的数据
        return byteArrayOutputStream.toByteArray();
    }

    class MyServletOutputStream extends ServletOutputStream {
        // 把response输出流中的数据写入字节流中
        private ByteArrayOutputStream byteArrayOutputStream;

        public MyServletOutputStream(ByteArrayOutputStream byteArrayOutputStream) {
            this.byteArrayOutputStream = byteArrayOutputStream;
        }

        @Override
        public boolean isReady() {
            return false;
        }

        @Override
        public void setWriteListener(WriteListener listener) {
        }

        @Override
        public void write(int b) throws IOException {
            byteArrayOutputStream.write(b);
        }
    }
}

