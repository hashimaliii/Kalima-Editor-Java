package DAL;

import java.util.ArrayList;
import java.util.List;

import DTO.PageDTO;

public class Pagination {
	
	private static int wordsPerPage = 1000;

	static public List<PageDTO> paginateText(String content) {
		List<PageDTO> pages = new ArrayList<>();
		int pageNumber = 1;
		String tempContent = "";
		
		if (content.length() > 0)
		{
			for (int i = 0; i < content.length(); i++)
			{
				tempContent += content.charAt(i);
				
				if (tempContent.length() >= wordsPerPage)
				{
					pages.add(new PageDTO(pageNumber, tempContent));
					pageNumber++;
					tempContent = "";
				}
			}
			
			if (tempContent.length() > 0)
			{
				pages.add(new PageDTO(pageNumber, tempContent));
				pageNumber++;
			}
		}
		else
		{
			pages.add(new PageDTO(pageNumber, tempContent));
		}
		
		return pages;
	}
}
