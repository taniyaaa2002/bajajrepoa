package co.sa.clsg;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	@GetMapping("/first")
	public List<String> retList()
	{
		List<String> li = new ArrayList<>();
		for(int i=1; i<101;i++)
		{
			li.add("Sqrt("+i+")="+Math.sqrt(i));
		}
		return li;
	}
	
	@PostMapping("/sec")
	public String retStra()
	{
		return "Post Method of the service";
	}
}
