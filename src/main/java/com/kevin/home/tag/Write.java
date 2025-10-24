package com.kevin.home.tag;

import java.io.IOException;
import java.lang.reflect.Method;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;
import jakarta.servlet.jsp.tagext.TagSupport;

public class Write extends TagSupport {
    private String property;

    public void setProperty(String property) {
        this.property = property;
    }
    
    @Override
    public int doStartTag() throws JspException {
    	try {
    		Object obj = pageContext.getAttribute("loop");
	    	if(obj != null) {
        		Method method = obj.getClass().getMethod("get" + capitalize(property));
        		String value = method.invoke(obj).toString();
        		JspWriter out = pageContext.getOut();
                out.print(value);
	    		
	    	}else {
	    		JspWriter out = pageContext.getOut();
	            out.print("asdffff sadff");
	    	}
    	} catch (Exception e) {
			e.printStackTrace();
		}
    	return SKIP_BODY;
    }

    private String capitalize(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }
}
