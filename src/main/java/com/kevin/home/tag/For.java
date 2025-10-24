package com.kevin.home.tag;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

import jakarta.servlet.jsp.JspContext;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.PageContext;
import jakarta.servlet.jsp.tagext.JspFragment;
import jakarta.servlet.jsp.tagext.JspTag;
import jakarta.servlet.jsp.tagext.SimpleTag;
import jakarta.servlet.jsp.tagext.TagSupport;

public class For extends TagSupport{
    private String property;
    // Add other attributes (end, step) here
    public void setProperty(String s) {
    	this.property = s;
    }
    
    private List list;

    @Override
    public int doStartTag() throws JspException {
    	try {
    		Object obj = pageContext.getAttribute("loop");
	    	if(obj != null) {
	    	}else {
	    		Object attributeValue = pageContext.getAttribute(property, PageContext.REQUEST_SCOPE);
	        	list = (List) attributeValue;
	        	if (list != null && !list.isEmpty()) {
	                obj = list.get(0);
	                pageContext.setAttribute("loop", obj);
	                return EVAL_BODY_INCLUDE;
	            }
	    	}
    	} catch (Exception e) {
			e.printStackTrace();
		}
    	Object attributeValue = pageContext.getAttribute(property, PageContext.REQUEST_SCOPE);
    	list = (List) attributeValue;
    	if (list != null && !list.isEmpty()) {
            Object obj = list.get(0);
            pageContext.setAttribute("loop", obj);
            return EVAL_BODY_INCLUDE;
        }
        return SKIP_BODY;
    }
    
    @Override
    public int doAfterBody() throws JspException {
    	list.remove(0);
        if (!list.isEmpty()) {
            Object obj = list.get(0);
            pageContext.setAttribute("loop", obj);
            return EVAL_BODY_AGAIN;
        }
        return SKIP_BODY;
    }
    
}