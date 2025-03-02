package com.app.service;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.app.summary.ReportDTO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Service
public class GeneralService {
	@PersistenceContext
	private EntityManager entityManager;

	public List<ReportDTO> showReports (Date startingDate, Date endingDate, String productName) {
		Query query = entityManager.createNativeQuery("CALL show_reports(:starting_date, :ending_date, :product_name)");
		query.setParameter("starting_date", startingDate);
		query.setParameter("ending_date", endingDate);
		query.setParameter("product_name", productName);

		@SuppressWarnings("unchecked")
		List<Object[]> queryResult = query.getResultList();
		return queryResult.stream().map(object -> {
			ReportDTO dto = new ReportDTO();
			dto.id = Long.parseLong(object[0].toString());
			dto.name = object[1].toString();
			dto.date = (Date) object[2];
			dto.productionShift = Integer.parseInt(object[3].toString());
			dto.appearance = object[4].toString();
			dto.structre = object[5].toString();
			dto.taste = object[6].toString();
			dto.smell = object[7].toString();
			dto.packaging = Boolean.parseBoolean(object[8].toString());
			dto.packageValidation = object[9] == null ? null : object[9].toString();
			dto.accepted = Boolean.parseBoolean(object[10].toString());
			dto.user = object[11].toString();
			dto.userShift = Integer.parseInt(object[12].toString());
			dto.mass1 = Integer.parseInt(object[13].toString());
			dto.mass2 = Integer.parseInt(object[14].toString());
			dto.mass3 = Integer.parseInt(object[15].toString());
			dto.mass4 = Integer.parseInt(object[16].toString());
			dto.mass5 = Integer.parseInt(object[17].toString());
			dto.mass6 = Integer.parseInt(object[18].toString());
			dto.mass7 = Integer.parseInt(object[19].toString());
			dto.mass8 = Integer.parseInt(object[20].toString());
			dto.mass9 = Integer.parseInt(object[21].toString());
			dto.mass10 = Integer.parseInt(object[22].toString());
			dto.averageMass = Double.parseDouble(object[23].toString());
			return dto;
		}).toList();
	}	
}