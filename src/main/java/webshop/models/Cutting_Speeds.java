package webshop.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Cutting_Speeds {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	private String VC_H_Full_25_35_;	
	private String VC_H_Full_25_35_HRC;
	private String VC_H_Full_25_45_;
	private String VC_H_Full_35_45_;
	private String VC_H_Full_40_HRC_;
	private String VC_H_Full_44_65_;
	private String VC_H_Full_45_52_;
	private String VC_H_Full_45_55_;	
	private String VC_H_Full_52_62_;	
	private String VC_H_Full_60_HRC_;
	private String VC_H_Full_65_HRC_;
	private String VC_H_Full_70_HRC_;
	
	private String VC_H_Open_25_35_;
	private String VC_H_Open_25_45_;
	private String VC_H_Open_35_45_;
	private String VC_H_Open_44_65_;
	private String VC_H_Open_45_52_;	
	private String VC_H_Open_45_55_;
	private String VC_H_Open_45_HRC_;
	private String VC_H_Open_52_62_;
	private String VC_H_Open_60_HRC_;
	private String VC_H_Open_65_HRC_;
	
	private String VC_K_Full_GGG_;
	private String VC_K_Full_GG_;	
	private String VC_K_Open_GGG_;
	private String VC_K_Open_GG_;
	
	private String VC_M_Full_INOX_;
	private String VC_M_Open_INOX_;
	
	private String VC_N_Full_AC_ADC_;
	private String VC_N_Full_AI_;
	private String VC_N_Full_CU;	
	private String VC_N_Full_W_CU;
	private String VC_N_Open_AC_ADC_;
	private String VC_N_Open_AI_;
	
	private String VC_P_Full_025_C_04;
	private String VC_P_Full_C_02_;
	private String VC_P_Full_C_045_;
	private String VC_P_Full_SCM;	
	private String VC_P_Open_025_C_04;
	private String VC_P_Open_C_02_;
	private String VC_P_Open_C_045_;
	private String VC_P_Open_SCM;
	
	private String VC_S_Full_Inconel_;
	private String VC_S_Full_Ni_;
	private String VC_S_Full_TiGr2_;
	private String VC_S_Full_Ti_;
	private String VC_S_Open_Inconel_;
	private String VC_S_Open_Ni_;
	private String VC_S_Open_TiGr2_;
	private String VC_S_Open_Ti_;
	
	

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "product_tap", referencedColumnName = "sku", unique = true)
	@JsonIgnore
	private Taps productTap;
	
	





	public Cutting_Speeds() {
		
	}




	public Cutting_Speeds(int id, String vC_H_Full_25_35_, String vC_H_Full_25_35_HRC, String vC_H_Full_25_45_,
			String vC_H_Full_35_45_, String vC_H_Full_40_HRC_, String vC_H_Full_44_65_, String vC_H_Full_45_52_,
			String vC_H_Full_45_55_, String vC_H_Full_52_62_, String vC_H_Full_60_HRC_, String vC_H_Full_65_HRC_,
			String vC_H_Full_70_HRC_, String vC_H_Open_25_35_, String vC_H_Open_25_45_, String vC_H_Open_35_45_,
			String vC_H_Open_44_65_, String vC_H_Open_45_52_, String vC_H_Open_45_55_, String vC_H_Open_45_HRC_,
			String vC_H_Open_52_62_, String vC_H_Open_60_HRC_, String vC_H_Open_65_HRC_, String vC_K_Full_GGG_,
			String vC_K_Full_GG_, String vC_K_Open_GGG_, String vC_K_Open_GG_, String vC_M_Full_INOX_,
			String vC_M_Open_INOX_, String vC_N_Full_AC_ADC_, String vC_N_Full_AI_, String vC_N_Full_CU,
			String vC_N_Full_W_CU, String vC_N_Open_AC_ADC_, String vC_N_Open_AI_, String vC_P_Full_025_C_04,
			String vC_P_Full_C_02_, String vC_P_Full_C_045_, String vC_P_Full_SCM, String vC_P_Open_025_C_04,
			String vC_P_Open_C_02_, String vC_P_Open_C_045_, String vC_P_Open_SCM, String vC_S_Full_Inconel_,
			String vC_S_Full_Ni_, String vC_S_Full_TiGr2_, String vC_S_Full_Ti_, String vC_S_Open_Inconel_,
			String vC_S_Open_Ni_, String vC_S_Open_TiGr2_, String vC_S_Open_Ti_, Taps productTap) {
		
		this.id = id;
		VC_H_Full_25_35_ = vC_H_Full_25_35_;
		VC_H_Full_25_35_HRC = vC_H_Full_25_35_HRC;
		VC_H_Full_25_45_ = vC_H_Full_25_45_;
		VC_H_Full_35_45_ = vC_H_Full_35_45_;
		VC_H_Full_40_HRC_ = vC_H_Full_40_HRC_;
		VC_H_Full_44_65_ = vC_H_Full_44_65_;
		VC_H_Full_45_52_ = vC_H_Full_45_52_;
		VC_H_Full_45_55_ = vC_H_Full_45_55_;
		VC_H_Full_52_62_ = vC_H_Full_52_62_;
		VC_H_Full_60_HRC_ = vC_H_Full_60_HRC_;
		VC_H_Full_65_HRC_ = vC_H_Full_65_HRC_;
		VC_H_Full_70_HRC_ = vC_H_Full_70_HRC_;
		VC_H_Open_25_35_ = vC_H_Open_25_35_;
		VC_H_Open_25_45_ = vC_H_Open_25_45_;
		VC_H_Open_35_45_ = vC_H_Open_35_45_;
		VC_H_Open_44_65_ = vC_H_Open_44_65_;
		VC_H_Open_45_52_ = vC_H_Open_45_52_;
		VC_H_Open_45_55_ = vC_H_Open_45_55_;
		VC_H_Open_45_HRC_ = vC_H_Open_45_HRC_;
		VC_H_Open_52_62_ = vC_H_Open_52_62_;
		VC_H_Open_60_HRC_ = vC_H_Open_60_HRC_;
		VC_H_Open_65_HRC_ = vC_H_Open_65_HRC_;
		VC_K_Full_GGG_ = vC_K_Full_GGG_;
		VC_K_Full_GG_ = vC_K_Full_GG_;
		VC_K_Open_GGG_ = vC_K_Open_GGG_;
		VC_K_Open_GG_ = vC_K_Open_GG_;
		VC_M_Full_INOX_ = vC_M_Full_INOX_;
		VC_M_Open_INOX_ = vC_M_Open_INOX_;
		VC_N_Full_AC_ADC_ = vC_N_Full_AC_ADC_;
		VC_N_Full_AI_ = vC_N_Full_AI_;
		VC_N_Full_CU = vC_N_Full_CU;
		VC_N_Full_W_CU = vC_N_Full_W_CU;
		VC_N_Open_AC_ADC_ = vC_N_Open_AC_ADC_;
		VC_N_Open_AI_ = vC_N_Open_AI_;
		VC_P_Full_025_C_04 = vC_P_Full_025_C_04;
		VC_P_Full_C_02_ = vC_P_Full_C_02_;
		VC_P_Full_C_045_ = vC_P_Full_C_045_;
		VC_P_Full_SCM = vC_P_Full_SCM;
		VC_P_Open_025_C_04 = vC_P_Open_025_C_04;
		VC_P_Open_C_02_ = vC_P_Open_C_02_;
		VC_P_Open_C_045_ = vC_P_Open_C_045_;
		VC_P_Open_SCM = vC_P_Open_SCM;
		VC_S_Full_Inconel_ = vC_S_Full_Inconel_;
		VC_S_Full_Ni_ = vC_S_Full_Ni_;
		VC_S_Full_TiGr2_ = vC_S_Full_TiGr2_;
		VC_S_Full_Ti_ = vC_S_Full_Ti_;
		VC_S_Open_Inconel_ = vC_S_Open_Inconel_;
		VC_S_Open_Ni_ = vC_S_Open_Ni_;
		VC_S_Open_TiGr2_ = vC_S_Open_TiGr2_;
		VC_S_Open_Ti_ = vC_S_Open_Ti_;
		this.productTap = productTap;
	}




	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
	}




	public String getVC_H_Full_25_35_() {
		return VC_H_Full_25_35_;
	}




	public void setVC_H_Full_25_35_(String vC_H_Full_25_35_) {
		VC_H_Full_25_35_ = vC_H_Full_25_35_;
	}




	public String getVC_H_Full_25_35_HRC() {
		return VC_H_Full_25_35_HRC;
	}




	public void setVC_H_Full_25_35_HRC(String vC_H_Full_25_35_HRC) {
		VC_H_Full_25_35_HRC = vC_H_Full_25_35_HRC;
	}




	public String getVC_H_Full_25_45_() {
		return VC_H_Full_25_45_;
	}




	public void setVC_H_Full_25_45_(String vC_H_Full_25_45_) {
		VC_H_Full_25_45_ = vC_H_Full_25_45_;
	}




	public String getVC_H_Full_35_45_() {
		return VC_H_Full_35_45_;
	}




	public void setVC_H_Full_35_45_(String vC_H_Full_35_45_) {
		VC_H_Full_35_45_ = vC_H_Full_35_45_;
	}




	public String getVC_H_Full_40_HRC_() {
		return VC_H_Full_40_HRC_;
	}




	public void setVC_H_Full_40_HRC_(String vC_H_Full_40_HRC_) {
		VC_H_Full_40_HRC_ = vC_H_Full_40_HRC_;
	}




	public String getVC_H_Full_44_65_() {
		return VC_H_Full_44_65_;
	}




	public void setVC_H_Full_44_65_(String vC_H_Full_44_65_) {
		VC_H_Full_44_65_ = vC_H_Full_44_65_;
	}




	public String getVC_H_Full_45_52_() {
		return VC_H_Full_45_52_;
	}




	public void setVC_H_Full_45_52_(String vC_H_Full_45_52_) {
		VC_H_Full_45_52_ = vC_H_Full_45_52_;
	}




	public String getVC_H_Full_45_55_() {
		return VC_H_Full_45_55_;
	}




	public void setVC_H_Full_45_55_(String vC_H_Full_45_55_) {
		VC_H_Full_45_55_ = vC_H_Full_45_55_;
	}




	public String getVC_H_Full_52_62_() {
		return VC_H_Full_52_62_;
	}




	public void setVC_H_Full_52_62_(String vC_H_Full_52_62_) {
		VC_H_Full_52_62_ = vC_H_Full_52_62_;
	}




	public String getVC_H_Full_60_HRC_() {
		return VC_H_Full_60_HRC_;
	}




	public void setVC_H_Full_60_HRC_(String vC_H_Full_60_HRC_) {
		VC_H_Full_60_HRC_ = vC_H_Full_60_HRC_;
	}




	public String getVC_H_Full_65_HRC_() {
		return VC_H_Full_65_HRC_;
	}




	public void setVC_H_Full_65_HRC_(String vC_H_Full_65_HRC_) {
		VC_H_Full_65_HRC_ = vC_H_Full_65_HRC_;
	}




	public String getVC_H_Full_70_HRC_() {
		return VC_H_Full_70_HRC_;
	}




	public void setVC_H_Full_70_HRC_(String vC_H_Full_70_HRC_) {
		VC_H_Full_70_HRC_ = vC_H_Full_70_HRC_;
	}




	public String getVC_H_Open_25_35_() {
		return VC_H_Open_25_35_;
	}




	public void setVC_H_Open_25_35_(String vC_H_Open_25_35_) {
		VC_H_Open_25_35_ = vC_H_Open_25_35_;
	}




	public String getVC_H_Open_25_45_() {
		return VC_H_Open_25_45_;
	}




	public void setVC_H_Open_25_45_(String vC_H_Open_25_45_) {
		VC_H_Open_25_45_ = vC_H_Open_25_45_;
	}




	public String getVC_H_Open_35_45_() {
		return VC_H_Open_35_45_;
	}




	public void setVC_H_Open_35_45_(String vC_H_Open_35_45_) {
		VC_H_Open_35_45_ = vC_H_Open_35_45_;
	}




	public String getVC_H_Open_44_65_() {
		return VC_H_Open_44_65_;
	}




	public void setVC_H_Open_44_65_(String vC_H_Open_44_65_) {
		VC_H_Open_44_65_ = vC_H_Open_44_65_;
	}




	public String getVC_H_Open_45_52_() {
		return VC_H_Open_45_52_;
	}




	public void setVC_H_Open_45_52_(String vC_H_Open_45_52_) {
		VC_H_Open_45_52_ = vC_H_Open_45_52_;
	}




	public String getVC_H_Open_45_55_() {
		return VC_H_Open_45_55_;
	}




	public void setVC_H_Open_45_55_(String vC_H_Open_45_55_) {
		VC_H_Open_45_55_ = vC_H_Open_45_55_;
	}




	public String getVC_H_Open_45_HRC_() {
		return VC_H_Open_45_HRC_;
	}




	public void setVC_H_Open_45_HRC_(String vC_H_Open_45_HRC_) {
		VC_H_Open_45_HRC_ = vC_H_Open_45_HRC_;
	}




	public String getVC_H_Open_52_62_() {
		return VC_H_Open_52_62_;
	}




	public void setVC_H_Open_52_62_(String vC_H_Open_52_62_) {
		VC_H_Open_52_62_ = vC_H_Open_52_62_;
	}




	public String getVC_H_Open_60_HRC_() {
		return VC_H_Open_60_HRC_;
	}




	public void setVC_H_Open_60_HRC_(String vC_H_Open_60_HRC_) {
		VC_H_Open_60_HRC_ = vC_H_Open_60_HRC_;
	}




	public String getVC_H_Open_65_HRC_() {
		return VC_H_Open_65_HRC_;
	}




	public void setVC_H_Open_65_HRC_(String vC_H_Open_65_HRC_) {
		VC_H_Open_65_HRC_ = vC_H_Open_65_HRC_;
	}




	public String getVC_K_Full_GGG_() {
		return VC_K_Full_GGG_;
	}




	public void setVC_K_Full_GGG_(String vC_K_Full_GGG_) {
		VC_K_Full_GGG_ = vC_K_Full_GGG_;
	}




	public String getVC_K_Full_GG_() {
		return VC_K_Full_GG_;
	}




	public void setVC_K_Full_GG_(String vC_K_Full_GG_) {
		VC_K_Full_GG_ = vC_K_Full_GG_;
	}




	public String getVC_K_Open_GGG_() {
		return VC_K_Open_GGG_;
	}




	public void setVC_K_Open_GGG_(String vC_K_Open_GGG_) {
		VC_K_Open_GGG_ = vC_K_Open_GGG_;
	}




	public String getVC_K_Open_GG_() {
		return VC_K_Open_GG_;
	}




	public void setVC_K_Open_GG_(String vC_K_Open_GG_) {
		VC_K_Open_GG_ = vC_K_Open_GG_;
	}




	public String getVC_M_Full_INOX_() {
		return VC_M_Full_INOX_;
	}




	public void setVC_M_Full_INOX_(String vC_M_Full_INOX_) {
		VC_M_Full_INOX_ = vC_M_Full_INOX_;
	}




	public String getVC_M_Open_INOX_() {
		return VC_M_Open_INOX_;
	}




	public void setVC_M_Open_INOX_(String vC_M_Open_INOX_) {
		VC_M_Open_INOX_ = vC_M_Open_INOX_;
	}




	public String getVC_N_Full_AC_ADC_() {
		return VC_N_Full_AC_ADC_;
	}




	public void setVC_N_Full_AC_ADC_(String vC_N_Full_AC_ADC_) {
		VC_N_Full_AC_ADC_ = vC_N_Full_AC_ADC_;
	}




	public String getVC_N_Full_AI_() {
		return VC_N_Full_AI_;
	}




	public void setVC_N_Full_AI_(String vC_N_Full_AI_) {
		VC_N_Full_AI_ = vC_N_Full_AI_;
	}




	public String getVC_N_Full_CU() {
		return VC_N_Full_CU;
	}




	public void setVC_N_Full_CU(String vC_N_Full_CU) {
		VC_N_Full_CU = vC_N_Full_CU;
	}




	public String getVC_N_Full_W_CU() {
		return VC_N_Full_W_CU;
	}




	public void setVC_N_Full_W_CU(String vC_N_Full_W_CU) {
		VC_N_Full_W_CU = vC_N_Full_W_CU;
	}




	public String getVC_N_Open_AC_ADC_() {
		return VC_N_Open_AC_ADC_;
	}




	public void setVC_N_Open_AC_ADC_(String vC_N_Open_AC_ADC_) {
		VC_N_Open_AC_ADC_ = vC_N_Open_AC_ADC_;
	}




	public String getVC_N_Open_AI_() {
		return VC_N_Open_AI_;
	}




	public void setVC_N_Open_AI_(String vC_N_Open_AI_) {
		VC_N_Open_AI_ = vC_N_Open_AI_;
	}




	public String getVC_P_Full_025_C_04() {
		return VC_P_Full_025_C_04;
	}




	public void setVC_P_Full_025_C_04(String vC_P_Full_025_C_04) {
		VC_P_Full_025_C_04 = vC_P_Full_025_C_04;
	}




	public String getVC_P_Full_C_02_() {
		return VC_P_Full_C_02_;
	}




	public void setVC_P_Full_C_02_(String vC_P_Full_C_02_) {
		VC_P_Full_C_02_ = vC_P_Full_C_02_;
	}




	public String getVC_P_Full_C_045_() {
		return VC_P_Full_C_045_;
	}




	public void setVC_P_Full_C_045_(String vC_P_Full_C_045_) {
		VC_P_Full_C_045_ = vC_P_Full_C_045_;
	}




	public String getVC_P_Full_SCM() {
		return VC_P_Full_SCM;
	}




	public void setVC_P_Full_SCM(String vC_P_Full_SCM) {
		VC_P_Full_SCM = vC_P_Full_SCM;
	}




	public String getVC_P_Open_025_C_04() {
		return VC_P_Open_025_C_04;
	}




	public void setVC_P_Open_025_C_04(String vC_P_Open_025_C_04) {
		VC_P_Open_025_C_04 = vC_P_Open_025_C_04;
	}




	public String getVC_P_Open_C_02_() {
		return VC_P_Open_C_02_;
	}




	public void setVC_P_Open_C_02_(String vC_P_Open_C_02_) {
		VC_P_Open_C_02_ = vC_P_Open_C_02_;
	}




	public String getVC_P_Open_C_045_() {
		return VC_P_Open_C_045_;
	}




	public void setVC_P_Open_C_045_(String vC_P_Open_C_045_) {
		VC_P_Open_C_045_ = vC_P_Open_C_045_;
	}




	public String getVC_P_Open_SCM() {
		return VC_P_Open_SCM;
	}




	public void setVC_P_Open_SCM(String vC_P_Open_SCM) {
		VC_P_Open_SCM = vC_P_Open_SCM;
	}




	public String getVC_S_Full_Inconel_() {
		return VC_S_Full_Inconel_;
	}




	public void setVC_S_Full_Inconel_(String vC_S_Full_Inconel_) {
		VC_S_Full_Inconel_ = vC_S_Full_Inconel_;
	}




	public String getVC_S_Full_Ni_() {
		return VC_S_Full_Ni_;
	}




	public void setVC_S_Full_Ni_(String vC_S_Full_Ni_) {
		VC_S_Full_Ni_ = vC_S_Full_Ni_;
	}




	public String getVC_S_Full_TiGr2_() {
		return VC_S_Full_TiGr2_;
	}




	public void setVC_S_Full_TiGr2_(String vC_S_Full_TiGr2_) {
		VC_S_Full_TiGr2_ = vC_S_Full_TiGr2_;
	}




	public String getVC_S_Full_Ti_() {
		return VC_S_Full_Ti_;
	}




	public void setVC_S_Full_Ti_(String vC_S_Full_Ti_) {
		VC_S_Full_Ti_ = vC_S_Full_Ti_;
	}




	public String getVC_S_Open_Inconel_() {
		return VC_S_Open_Inconel_;
	}




	public void setVC_S_Open_Inconel_(String vC_S_Open_Inconel_) {
		VC_S_Open_Inconel_ = vC_S_Open_Inconel_;
	}




	public String getVC_S_Open_Ni_() {
		return VC_S_Open_Ni_;
	}




	public void setVC_S_Open_Ni_(String vC_S_Open_Ni_) {
		VC_S_Open_Ni_ = vC_S_Open_Ni_;
	}




	public String getVC_S_Open_TiGr2_() {
		return VC_S_Open_TiGr2_;
	}




	public void setVC_S_Open_TiGr2_(String vC_S_Open_TiGr2_) {
		VC_S_Open_TiGr2_ = vC_S_Open_TiGr2_;
	}




	public String getVC_S_Open_Ti_() {
		return VC_S_Open_Ti_;
	}




	public void setVC_S_Open_Ti_(String vC_S_Open_Ti_) {
		VC_S_Open_Ti_ = vC_S_Open_Ti_;
	}




	public Taps getProductTap() {
		return productTap;
	}




	public void setProductTap(Taps productTap) {
		this.productTap = productTap;
	}

	
}
