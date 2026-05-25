package pe.unica.admision.Model;


import jakarta.persistence.*;

@Entity
@Table (name = "claves")
public class Clave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "litho", length = 6)
    private String litho;

    @Column(name = "tema", length = 1)
    private String tema;

    @Column(name = "preg_001", length = 1) private String preg001;
    @Column(name = "preg_002", length = 1) private String preg002;
    @Column(name = "preg_003", length = 1) private String preg003;
    @Column(name = "preg_004", length = 1) private String preg004;
    @Column(name = "preg_005", length = 1) private String preg005;
    @Column(name = "preg_006", length = 1) private String preg006;
    @Column(name = "preg_007", length = 1) private String preg007;
    @Column(name = "preg_008", length = 1) private String preg008;
    @Column(name = "preg_009", length = 1) private String preg009;
    @Column(name = "preg_010", length = 1) private String preg010;
    @Column(name = "preg_011", length = 1) private String preg011;
    @Column(name = "preg_012", length = 1) private String preg012;
    @Column(name = "preg_013", length = 1) private String preg013;
    @Column(name = "preg_014", length = 1) private String preg014;
    @Column(name = "preg_015", length = 1) private String preg015;
    @Column(name = "preg_016", length = 1) private String preg016;
    @Column(name = "preg_017", length = 1) private String preg017;
    @Column(name = "preg_018", length = 1) private String preg018;
    @Column(name = "preg_019", length = 1) private String preg019;
    @Column(name = "preg_020", length = 1) private String preg020;
    @Column(name = "preg_021", length = 1) private String preg021;
    @Column(name = "preg_022", length = 1) private String preg022;
    @Column(name = "preg_023", length = 1) private String preg023;
    @Column(name = "preg_024", length = 1) private String preg024;
    @Column(name = "preg_025", length = 1) private String preg025;
    @Column(name = "preg_026", length = 1) private String preg026;
    @Column(name = "preg_027", length = 1) private String preg027;
    @Column(name = "preg_028", length = 1) private String preg028;
    @Column(name = "preg_029", length = 1) private String preg029;
    @Column(name = "preg_030", length = 1) private String preg030;
    @Column(name = "preg_031", length = 1) private String preg031;
    @Column(name = "preg_032", length = 1) private String preg032;
    @Column(name = "preg_033", length = 1) private String preg033;
    @Column(name = "preg_034", length = 1) private String preg034;
    @Column(name = "preg_035", length = 1) private String preg035;
    @Column(name = "preg_036", length = 1) private String preg036;
    @Column(name = "preg_037", length = 1) private String preg037;
    @Column(name = "preg_038", length = 1) private String preg038;
    @Column(name = "preg_039", length = 1) private String preg039;
    @Column(name = "preg_040", length = 1) private String preg040;
    @Column(name = "preg_041", length = 1) private String preg041;
    @Column(name = "preg_042", length = 1) private String preg042;
    @Column(name = "preg_043", length = 1) private String preg043;
    @Column(name = "preg_044", length = 1) private String preg044;
    @Column(name = "preg_045", length = 1) private String preg045;
    @Column(name = "preg_046", length = 1) private String preg046;
    @Column(name = "preg_047", length = 1) private String preg047;
    @Column(name = "preg_048", length = 1) private String preg048;
    @Column(name = "preg_049", length = 1) private String preg049;
    @Column(name = "preg_050", length = 1) private String preg050;
    @Column(name = "preg_051", length = 1) private String preg051;
    @Column(name = "preg_052", length = 1) private String preg052;
    @Column(name = "preg_053", length = 1) private String preg053;
    @Column(name = "preg_054", length = 1) private String preg054;
    @Column(name = "preg_055", length = 1) private String preg055;
    @Column(name = "preg_056", length = 1) private String preg056;
    @Column(name = "preg_057", length = 1) private String preg057;
    @Column(name = "preg_058", length = 1) private String preg058;
    @Column(name = "preg_059", length = 1) private String preg059;
    @Column(name = "preg_060", length = 1) private String preg060;
    @Column(name = "preg_061", length = 1) private String preg061;
    @Column(name = "preg_062", length = 1) private String preg062;
    @Column(name = "preg_063", length = 1) private String preg063;
    @Column(name = "preg_064", length = 1) private String preg064;
    @Column(name = "preg_065", length = 1) private String preg065;
    @Column(name = "preg_066", length = 1) private String preg066;
    @Column(name = "preg_067", length = 1) private String preg067;
    @Column(name = "preg_068", length = 1) private String preg068;
    @Column(name = "preg_069", length = 1) private String preg069;
    @Column(name = "preg_070", length = 1) private String preg070;
    @Column(name = "preg_071", length = 1) private String preg071;
    @Column(name = "preg_072", length = 1) private String preg072;
    @Column(name = "preg_073", length = 1) private String preg073;
    @Column(name = "preg_074", length = 1) private String preg074;
    @Column(name = "preg_075", length = 1) private String preg075;
    @Column(name = "preg_076", length = 1) private String preg076;
    @Column(name = "preg_077", length = 1) private String preg077;
    @Column(name = "preg_078", length = 1) private String preg078;
    @Column(name = "preg_079", length = 1) private String preg079;
    @Column(name = "preg_080", length = 1) private String preg080;
    @Column(name = "preg_081", length = 1) private String preg081;
    @Column(name = "preg_082", length = 1) private String preg082;
    @Column(name = "preg_083", length = 1) private String preg083;
    @Column(name = "preg_084", length = 1) private String preg084;
    @Column(name = "preg_085", length = 1) private String preg085;
    @Column(name = "preg_086", length = 1) private String preg086;
    @Column(name = "preg_087", length = 1) private String preg087;
    @Column(name = "preg_088", length = 1) private String preg088;
    @Column(name = "preg_089", length = 1) private String preg089;
    @Column(name = "preg_090", length = 1) private String preg090;
    @Column(name = "preg_091", length = 1) private String preg091;
    @Column(name = "preg_092", length = 1) private String preg092;
    @Column(name = "preg_093", length = 1) private String preg093;
    @Column(name = "preg_094", length = 1) private String preg094;
    @Column(name = "preg_095", length = 1) private String preg095;
    @Column(name = "preg_096", length = 1) private String preg096;
    @Column(name = "preg_097", length = 1) private String preg097;
    @Column(name = "preg_098", length = 1) private String preg098;
    @Column(name = "preg_099", length = 1) private String preg099;
    @Column(name = "preg_100", length = 1) private String preg100;


    public Clave() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLitho() { return litho; }
    public void setLitho(String litho) { this.litho = litho; }
    public String getTema() { return tema; }
    public void setTema(String tema) { this.tema = tema; }
    public String getPreg001() { return preg001; }
    public void setPreg001(String preg001) { this.preg001 = preg001; }
    public String getPreg002() { return preg002; }
    public void setPreg002(String preg002) { this.preg002 = preg002; }
    public String getPreg003() { return preg003; }
    public void setPreg003(String preg003) { this.preg003 = preg003; }
    public String getPreg004() { return preg004; }
    public void setPreg004(String preg004) { this.preg004 = preg004; }
    public String getPreg005() { return preg005; }
    public void setPreg005(String preg005) { this.preg005 = preg005; }
    public String getPreg006() { return preg006; }
    public void setPreg006(String preg006) { this.preg006 = preg006; }
    public String getPreg007() { return preg007; }
    public void setPreg007(String preg007) { this.preg007 = preg007; }
    public String getPreg008() { return preg008; }
    public void setPreg008(String preg008) { this.preg008 = preg008; }
    public String getPreg009() { return preg009; }
    public void setPreg009(String preg009) { this.preg009 = preg009; }
    public String getPreg010() { return preg010; }
    public void setPreg010(String preg010) { this.preg010 = preg010; }
    public String getPreg011() { return preg011; }
    public void setPreg011(String preg011) { this.preg011 = preg011; }
    public String getPreg012() { return preg012; }
    public void setPreg012(String preg012) { this.preg012 = preg012; }
    public String getPreg013() { return preg013; }
    public void setPreg013(String preg013) { this.preg013 = preg013; }
    public String getPreg014() { return preg014; }
    public void setPreg014(String preg014) { this.preg014 = preg014; }
    public String getPreg015() { return preg015; }
    public void setPreg015(String preg015) { this.preg015 = preg015; }
    public String getPreg016() { return preg016; }
    public void setPreg016(String preg016) { this.preg016 = preg016; }
    public String getPreg017() { return preg017; }
    public void setPreg017(String preg017) { this.preg017 = preg017; }
    public String getPreg018() { return preg018; }
    public void setPreg018(String preg018) { this.preg018 = preg018; }
    public String getPreg019() { return preg019; }
    public void setPreg019(String preg019) { this.preg019 = preg019; }
    public String getPreg020() { return preg020; }
    public void setPreg020(String preg020) { this.preg020 = preg020; }
    public String getPreg021() { return preg021; }
    public void setPreg021(String preg021) { this.preg021 = preg021; }
    public String getPreg022() { return preg022; }
    public void setPreg022(String preg022) { this.preg022 = preg022; }
    public String getPreg023() { return preg023; }
    public void setPreg023(String preg023) { this.preg023 = preg023; }
    public String getPreg024() { return preg024; }
    public void setPreg024(String preg024) { this.preg024 = preg024; }
    public String getPreg025() { return preg025; }
    public void setPreg025(String preg025) { this.preg025 = preg025; }
    public String getPreg026() { return preg026; }
    public void setPreg026(String preg026) { this.preg026 = preg026; }
    public String getPreg027() { return preg027; }
    public void setPreg027(String preg027) { this.preg027 = preg027; }
    public String getPreg028() { return preg028; }
    public void setPreg028(String preg028) { this.preg028 = preg028; }
    public String getPreg029() { return preg029; }
    public void setPreg029(String preg029) { this.preg029 = preg029; }
    public String getPreg030() { return preg030; }
    public void setPreg030(String preg030) { this.preg030 = preg030; }
    public String getPreg031() { return preg031; }
    public void setPreg031(String preg031) { this.preg031 = preg031; }
    public String getPreg032() { return preg032; }
    public void setPreg032(String preg032) { this.preg032 = preg032; }
    public String getPreg033() { return preg033; }
    public void setPreg033(String preg033) { this.preg033 = preg033; }
    public String getPreg034() { return preg034; }
    public void setPreg034(String preg034) { this.preg034 = preg034; }
    public String getPreg035() { return preg035; }
    public void setPreg035(String preg035) { this.preg035 = preg035; }
    public String getPreg036() { return preg036; }
    public void setPreg036(String preg036) { this.preg036 = preg036; }
    public String getPreg037() { return preg037; }
    public void setPreg037(String preg037) { this.preg037 = preg037; }
    public String getPreg038() { return preg038; }
    public void setPreg038(String preg038) { this.preg038 = preg038; }
    public String getPreg039() { return preg039; }
    public void setPreg039(String preg039) { this.preg039 = preg039; }
    public String getPreg040() { return preg040; }
    public void setPreg040(String preg040) { this.preg040 = preg040; }
    public String getPreg041() { return preg041; }
    public void setPreg041(String preg041) { this.preg041 = preg041; }
    public String getPreg042() { return preg042; }
    public void setPreg042(String preg042) { this.preg042 = preg042; }
    public String getPreg043() { return preg043; }
    public void setPreg043(String preg043) { this.preg043 = preg043; }
    public String getPreg044() { return preg044; }
    public void setPreg044(String preg044) { this.preg044 = preg044; }
    public String getPreg045() { return preg045; }
    public void setPreg045(String preg045) { this.preg045 = preg045; }
    public String getPreg046() { return preg046; }
    public void setPreg046(String preg046) { this.preg046 = preg046; }
    public String getPreg047() { return preg047; }
    public void setPreg047(String preg047) { this.preg047 = preg047; }
    public String getPreg048() { return preg048; }
    public void setPreg048(String preg048) { this.preg048 = preg048; }
    public String getPreg049() { return preg049; }
    public void setPreg049(String preg049) { this.preg049 = preg049; }
    public String getPreg050() { return preg050; }
    public void setPreg050(String preg050) { this.preg050 = preg050; }
    public String getPreg051() { return preg051; }
    public void setPreg051(String preg051) { this.preg051 = preg051; }
    public String getPreg052() { return preg052; }
    public void setPreg052(String preg052) { this.preg052 = preg052; }
    public String getPreg053() { return preg053; }
    public void setPreg053(String preg053) { this.preg053 = preg053; }
    public String getPreg054() { return preg054; }
    public void setPreg054(String preg054) { this.preg054 = preg054; }
    public String getPreg055() { return preg055; }
    public void setPreg055(String preg055) { this.preg055 = preg055; }
    public String getPreg056() { return preg056; }
    public void setPreg056(String preg056) { this.preg056 = preg056; }
    public String getPreg057() { return preg057; }
    public void setPreg057(String preg057) { this.preg057 = preg057; }
    public String getPreg058() { return preg058; }
    public void setPreg058(String preg058) { this.preg058 = preg058; }
    public String getPreg059() { return preg059; }
    public void setPreg059(String preg059) { this.preg059 = preg059; }
    public String getPreg060() { return preg060; }
    public void setPreg060(String preg060) { this.preg060 = preg060; }
    public String getPreg061() { return preg061; }
    public void setPreg061(String preg061) { this.preg061 = preg061; }
    public String getPreg062() { return preg062; }
    public void setPreg062(String preg062) { this.preg062 = preg062; }
    public String getPreg063() { return preg063; }
    public void setPreg063(String preg063) { this.preg063 = preg063; }
    public String getPreg064() { return preg064; }
    public void setPreg064(String preg064) { this.preg064 = preg064; }
    public String getPreg065() { return preg065; }
    public void setPreg065(String preg065) { this.preg065 = preg065; }
    public String getPreg066() { return preg066; }
    public void setPreg066(String preg066) { this.preg066 = preg066; }
    public String getPreg067() { return preg067; }
    public void setPreg067(String preg067) { this.preg067 = preg067; }
    public String getPreg068() { return preg068; }
    public void setPreg068(String preg068) { this.preg068 = preg068; }
    public String getPreg069() { return preg069; }
    public void setPreg069(String preg069) { this.preg069 = preg069; }
    public String getPreg070() { return preg070; }
    public void setPreg070(String preg070) { this.preg070 = preg070; }
    public String getPreg071() { return preg071; }
    public void setPreg071(String preg071) { this.preg071 = preg071; }
    public String getPreg072() { return preg072; }
    public void setPreg072(String preg072) { this.preg072 = preg072; }
    public String getPreg073() { return preg073; }
    public void setPreg073(String preg073) { this.preg073 = preg073; }
    public String getPreg074() { return preg074; }
    public void setPreg074(String preg074) { this.preg074 = preg074; }
    public String getPreg075() { return preg075; }
    public void setPreg075(String preg075) { this.preg075 = preg075; }
    public String getPreg076() { return preg076; }
    public void setPreg076(String preg076) { this.preg076 = preg076; }
    public String getPreg077() { return preg077; }
    public void setPreg077(String preg077) { this.preg077 = preg077; }
    public String getPreg078() { return preg078; }
    public void setPreg078(String preg078) { this.preg078 = preg078; }
    public String getPreg079() { return preg079; }
    public void setPreg079(String preg079) { this.preg079 = preg079; }
    public String getPreg080() { return preg080; }
    public void setPreg080(String preg080) { this.preg080 = preg080; }
    public String getPreg081() { return preg081; }
    public void setPreg081(String preg081) { this.preg081 = preg081; }
    public String getPreg082() { return preg082; }
    public void setPreg082(String preg082) { this.preg082 = preg082; }
    public String getPreg083() { return preg083; }
    public void setPreg083(String preg083) { this.preg083 = preg083; }
    public String getPreg084() { return preg084; }
    public void setPreg084(String preg084) { this.preg084 = preg084; }
    public String getPreg085() { return preg085; }
    public void setPreg085(String preg085) { this.preg085 = preg085; }
    public String getPreg086() { return preg086; }
    public void setPreg086(String preg086) { this.preg086 = preg086; }
    public String getPreg087() { return preg087; }
    public void setPreg087(String preg087) { this.preg087 = preg087; }
    public String getPreg088() { return preg088; }
    public void setPreg088(String preg088) { this.preg088 = preg088; }
    public String getPreg089() { return preg089; }
    public void setPreg089(String preg089) { this.preg089 = preg089; }
    public String getPreg090() { return preg090; }
    public void setPreg090(String preg090) { this.preg090 = preg090; }
    public String getPreg091() { return preg091; }
    public void setPreg091(String preg091) { this.preg091 = preg091; }
    public String getPreg092() { return preg092; }
    public void setPreg092(String preg092) { this.preg092 = preg092; }
    public String getPreg093() { return preg093; }
    public void setPreg093(String preg093) { this.preg093 = preg093; }
    public String getPreg094() { return preg094; }
    public void setPreg094(String preg094) { this.preg094 = preg094; }
    public String getPreg095() { return preg095; }
    public void setPreg095(String preg095) { this.preg095 = preg095; }
    public String getPreg096() { return preg096; }
    public void setPreg096(String preg096) { this.preg096 = preg096; }
    public String getPreg097() { return preg097; }
    public void setPreg097(String preg097) { this.preg097 = preg097; }
    public String getPreg098() { return preg098; }
    public void setPreg098(String preg098) { this.preg098 = preg098; }
    public String getPreg099() { return preg099; }
    public void setPreg099(String preg099) { this.preg099 = preg099; }
    public String getPreg100() { return preg100; }
    public void setPreg100(String preg100) { this.preg100 = preg100; }

    //Método utilitario para obtener respuesta por número de pregunta
    public String getRespuestaPorNumero(int numero) {
        return switch (numero) {
            case 1 -> preg001; case 2 -> preg002; case 3 -> preg003;
            case 4 -> preg004; case 5 -> preg005; case 6 -> preg006;
            case 7 -> preg007; case 8 -> preg008; case 9 -> preg009;
            case 10 -> preg010; case 11 -> preg011; case 12 -> preg012;
            case 13 -> preg013; case 14 -> preg014; case 15 -> preg015;
            case 16 -> preg016; case 17 -> preg017; case 18 -> preg018;
            case 19 -> preg019; case 20 -> preg020; case 21 -> preg021;
            case 22 -> preg022; case 23 -> preg023; case 24 -> preg024;
            case 25 -> preg025; case 26 -> preg026; case 27 -> preg027;
            case 28 -> preg028; case 29 -> preg029; case 30 -> preg030;
            case 31 -> preg031; case 32 -> preg032; case 33 -> preg033;
            case 34 -> preg034; case 35 -> preg035; case 36 -> preg036;
            case 37 -> preg037; case 38 -> preg038; case 39 -> preg039;
            case 40 -> preg040; case 41 -> preg041; case 42 -> preg042;
            case 43 -> preg043; case 44 -> preg044; case 45 -> preg045;
            case 46 -> preg046; case 47 -> preg047; case 48 -> preg048;
            case 49 -> preg049; case 50 -> preg050; case 51 -> preg051;
            case 52 -> preg052; case 53 -> preg053; case 54 -> preg054;
            case 55 -> preg055; case 56 -> preg056; case 57 -> preg057;
            case 58 -> preg058; case 59 -> preg059; case 60 -> preg060;
            case 61 -> preg061; case 62 -> preg062; case 63 -> preg063;
            case 64 -> preg064; case 65 -> preg065; case 66 -> preg066;
            case 67 -> preg067; case 68 -> preg068; case 69 -> preg069;
            case 70 -> preg070; case 71 -> preg071; case 72 -> preg072;
            case 73 -> preg073; case 74 -> preg074; case 75 -> preg075;
            case 76 -> preg076; case 77 -> preg077; case 78 -> preg078;
            case 79 -> preg079; case 80 -> preg080; case 81 -> preg081;
            case 82 -> preg082; case 83 -> preg083; case 84 -> preg084;
            case 85 -> preg085; case 86 -> preg086; case 87 -> preg087;
            case 88 -> preg088; case 89 -> preg089; case 90 -> preg090;
            case 91 -> preg091; case 92 -> preg092; case 93 -> preg093;
            case 94 -> preg094; case 95 -> preg095; case 96 -> preg096;
            case 97 -> preg097; case 98 -> preg098; case 99 -> preg099;
            case 100 -> preg100;
            default -> null;
        };
    }

    // Método utilitario para asignar respuesta por número
    public void setRespuestaPorNumero(int numero, String valor) {
        switch (numero) {
            case 1 -> preg001 = valor;
            case 2 -> preg002 = valor;
            case 3 -> preg003 = valor;
            case 4 -> preg004 = valor;
            case 5 -> preg005 = valor;
            case 6 -> preg006 = valor;
            case 7 -> preg007 = valor;
            case 8 -> preg008 = valor;
            case 9 -> preg009 = valor;
            case 10 -> preg010 = valor;
            case 11 -> preg011 = valor;
            case 12 -> preg012 = valor;
            case 13 -> preg013 = valor;
            case 14 -> preg014 = valor;
            case 15 -> preg015 = valor;
            case 16 -> preg016 = valor;
            case 17 -> preg017 = valor;
            case 18 -> preg018 = valor;
            case 19 -> preg019 = valor;
            case 20 -> preg020 = valor;
            case 21 -> preg021 = valor;
            case 22 -> preg022 = valor;
            case 23 -> preg023 = valor;
            case 24 -> preg024 = valor;
            case 25 -> preg025 = valor;
            case 26 -> preg026 = valor;
            case 27 -> preg027 = valor;
            case 28 -> preg028 = valor;
            case 29 -> preg029 = valor;
            case 30 -> preg030 = valor;
            case 31 -> preg031 = valor;
            case 32 -> preg032 = valor;
            case 33 -> preg033 = valor;
            case 34 -> preg034 = valor;
            case 35 -> preg035 = valor;
            case 36 -> preg036 = valor;
            case 37 -> preg037 = valor;
            case 38 -> preg038 = valor;
            case 39 -> preg039 = valor;
            case 40 -> preg040 = valor;
            case 41 -> preg041 = valor;
            case 42 -> preg042 = valor;
            case 43 -> preg043 = valor;
            case 44 -> preg044 = valor;
            case 45 -> preg045 = valor;
            case 46 -> preg046 = valor;
            case 47 -> preg047 = valor;
            case 48 -> preg048 = valor;
            case 49 -> preg049 = valor;
            case 50 -> preg050 = valor;
            case 51 -> preg051 = valor;
            case 52 -> preg052 = valor;
            case 53 -> preg053 = valor;
            case 54 -> preg054 = valor;
            case 55 -> preg055 = valor;
            case 56 -> preg056 = valor;
            case 57 -> preg057 = valor;
            case 58 -> preg058 = valor;
            case 59 -> preg059 = valor;
            case 60 -> preg060 = valor;
            case 61 -> preg061 = valor;
            case 62 -> preg062 = valor;
            case 63 -> preg063 = valor;
            case 64 -> preg064 = valor;
            case 65 -> preg065 = valor;
            case 66 -> preg066 = valor;
            case 67 -> preg067 = valor;
            case 68 -> preg068 = valor;
            case 69 -> preg069 = valor;
            case 70 -> preg070 = valor;
            case 71 -> preg071 = valor;
            case 72 -> preg072 = valor;
            case 73 -> preg073 = valor;
            case 74 -> preg074 = valor;
            case 75 -> preg075 = valor;
            case 76 -> preg076 = valor;
            case 77 -> preg077 = valor;
            case 78 -> preg078 = valor;
            case 79 -> preg079 = valor;
            case 80 -> preg080 = valor;
            case 81 -> preg081 = valor;
            case 82 -> preg082 = valor;
            case 83 -> preg083 = valor;
            case 84 -> preg084 = valor;
            case 85 -> preg085 = valor;
            case 86 -> preg086 = valor;
            case 87 -> preg087 = valor;
            case 88 -> preg088 = valor;
            case 89 -> preg089 = valor;
            case 90 -> preg090 = valor;
            case 91 -> preg091 = valor;
            case 92 -> preg092 = valor;
            case 93 -> preg093 = valor;
            case 94 -> preg094 = valor;
            case 95 -> preg095 = valor;
            case 96 -> preg096 = valor;
            case 97 -> preg097 = valor;
            case 98 -> preg098 = valor;
            case 99 -> preg099 = valor;
            case 100 -> preg100 = valor;
        }
    }
}
