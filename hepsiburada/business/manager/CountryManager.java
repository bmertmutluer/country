package ibmtal.hepsiburada.business.manager;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ibmtal.hepsiburada.business.services.CountryService;
import ibmtal.hepsiburada.core.result.ErrorItem;
import ibmtal.hepsiburada.core.result.Result;
import ibmtal.hepsiburada.database.CountryDao;
import ibmtal.hepsiburada.entities.Country;

@Service
public class CountryManager implements CountryService {
	private CountryDao countryDao;
	
	@Autowired
	public CountryManager(CountryDao countryDao) {
		super();
		this.countryDao = countryDao;
	}


	@Override
	public Country add(Country country) {
		// TODO Auto-generated method stub
		Country newCountry=this.countryDao.save(country);
		return newCountry;
	}
	@Override
	public ArrayList<Country> getAll() {
		return (ArrayList<Country>) this.countryDao.findAll();
	}

	@Override
	public Result<Country> newCountry(Country country) {
		Result result=new Result<Country>();
		//city name i bos mu
		if(country.getName().isEmpty()) {
			result.addError(10, "name", "Boş Bırakılamaz.");
		}
		if(country.getName().length()>40) {
			result.addError(10, "name", "En Fazla 20 Karakter");
		}
		return result;
	}




}
