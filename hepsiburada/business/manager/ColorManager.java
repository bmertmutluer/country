package ibmtal.hepsiburada.business.manager;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ibmtal.hepsiburada.business.services.ColorService;
import ibmtal.hepsiburada.core.result.Result;
import ibmtal.hepsiburada.database.ColorDao;
import ibmtal.hepsiburada.entities.Color;
@Service
public class ColorManager implements ColorService {
	private ColorDao colorDao;
	@Autowired
	public ColorManager(ColorDao colorDao) {
		super();
		this.colorDao = colorDao;
	}
	@Override
	public Color add(Color color) {
		Color newColor=this.colorDao.save(color);
		return newColor;
	}
	@Override
	public ArrayList<Color> getAll() {
		// TODO Auto-generated method stub
		return (ArrayList<Color>)this.colorDao.findAll();
	}
	@Override
	public Result<Color> newColor(Color color) {
		Result result=new Result<Color>();
		if(color.getName().isEmpty()) {
			result.addError(12, "name", "Bir Değer Giriniz");
		}
		if(color.getName().length()>10) {
			result.addError(12, "name", "En Fazla 10 Karakter");
		}
		if(color.getCode().isEmpty()) {
			result.addError(15, "code", "Bir Kod Giriniz");
		}
		if(color.getCode().length()>15) {
			result.addError(15, "code", "En Fazla 15 Karakter");
		}
		return result;
	}
	
}
