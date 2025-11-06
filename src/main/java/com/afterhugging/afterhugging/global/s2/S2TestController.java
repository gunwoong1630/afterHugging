package com.afterhugging.afterhugging.global.s2;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.afterhugging.afterhugging.global.s2.utils.S2Utils;
import com.google.common.geometry.S2CellId;

@Controller
@RequestMapping("/test/s2")
public class S2TestController {

	@GetMapping
	public String viewS2CellIds(Model model) {
		Double lat =36.397751158680926;
		Double lng = 127.40353270481855;
		int level = 15;

		List<Long> nearbyCells = S2Utils.getNearbyCellIds(lat, lng, level);
		List<double[]> coordinates = S2Utils.cellIdsToLatLng(nearbyCells);

		model.addAttribute("coordinates", coordinates);

		return "test/viewS2CellId";
	}
}
