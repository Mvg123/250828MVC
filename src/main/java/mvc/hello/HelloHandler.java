package mvc.hello;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import mvc.command.CommandHandler;

public class HelloHandler implements CommandHandler {
	
	public String process(HttpServletRequest request, HttpServletResponse response) throws Exception{
		request.setAttribute("hello", "안녕하세요!");
		return "/WEB-INF/view/hello.jsp"; // forward할 JSP 경로 반환
	}
}
