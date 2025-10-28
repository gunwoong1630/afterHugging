package com.afterhugging.afterhugging.global.s2.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.google.common.geometry.S2Cell;
import com.google.common.geometry.S2CellId;
import com.google.common.geometry.S2CellUnion;
import com.google.common.geometry.S2LatLng;
import com.google.common.geometry.S2LatLngRect;
import com.google.common.geometry.S2RegionCoverer;

import lombok.experimental.UtilityClass;

@UtilityClass
public class S2Utils {

	/**
	 * 특정 위도/경도 좌표에 해당하는 셀 ID 반환
	 */
	public long getCellId(double lat, double lng,int level) {
		S2LatLng latLng = S2LatLng.fromDegrees(lat, lng);
		S2CellId cellId = S2CellId.fromLatLng(latLng).parent(level);
		return cellId.id();
	}

	/**
	 * S2CellId (long) → 위경도 변환
	 */
	public static double[] toLatLng(long s2CellId) {
		S2CellId cellId = new S2CellId(s2CellId);
		S2LatLng latLng = cellId.toLatLng();
		return new double[] {latLng.latDegrees(), latLng.lngDegrees()};
	}


	/**
	 * 현재 셀 + 8개 주변 셀 (총 9개) → 반경 500m 정도 대략 커버
	 */
	public static List<Long> getNearbyCellIds(double latitude, double longitude, int level) {
		S2CellId centerCell = S2CellId.fromLatLng(S2LatLng.fromDegrees(latitude, longitude))
			.parent(level);

		List<S2CellId> cells = new ArrayList<>();
		cells.add(centerCell);

		centerCell.getAllNeighbors(level, cells);
		return cells.stream().map(S2CellId::id).toList();
	}

	public static List<double[]> cellIdsToLatLng(List<Long> cells) {
		return cells.stream()
			.map(S2CellId::new)
			.map(cell -> {
				S2LatLng latLng = cell.toLatLng();
				return new double[] {latLng.latDegrees(), latLng.lngDegrees()};
			})
			.toList();
	}

	/**
	 * 주어진 지도 영역 안의 모든 S2 셀 ID를 반환
	 */
	public List<Long> getCellIdsInBounds(double southWestLat, double southWestLng,
		double northEastLat, double northEastLng,int level) {

		// 경계 박스 생성
		S2LatLngRect rect = S2LatLngRect.fromPointPair(
			S2LatLng.fromDegrees(southWestLat, southWestLng),
			S2LatLng.fromDegrees(northEastLat, northEastLng)
		);

		// RegionCoverer 설정
		S2RegionCoverer coverer = S2RegionCoverer.builder()
			.setMinLevel(level)
			.setMaxLevel(level)
			.setMaxCells(500) // 너무 많아지지 않도록 제한
			.build();

		// 커버링 수행
		S2CellUnion cellUnion = coverer.getCovering(rect);

		// Long ID 리스트로 변환
		List<Long> cellIds = new ArrayList<>();
		for (S2CellId id : cellUnion.cellIds()) {
			cellIds.add(id.id());
		}

		return cellIds;
	}


}
