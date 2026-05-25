package pe.unica.admision.Model;


import jakarta.persistence.*;

@Entity
@Table (name = "respuestas")
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "litho", length = 6)
    private String litho;

    @Column(name = "codigo", length = 8)
    private String codigo;

    @Column(name = "tema", length = 1)
    private String tema;

    @ManyToOne
    @JoinColumn(name = "id_clave")
    private Clave clave;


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

    public Respuesta() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLitho() { return litho; }
    public void setLitho(String litho) { this.litho = litho; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getTema() { return tema; }
    public Clave getClave() { return clave; }
    public void setClave(Clave clave) { this.clave = clave; }
    public void setTema(String tema) { this.tema = tema; }
    public String getPreg001() { return preg001; }
    public void setPreg001(String p) { this.preg001 = p; }
    public String getPreg002() { return preg002; }
    public void setPreg002(String p) { this.preg002 = p; }
    public String getPreg003() { return preg003; }
    public void setPreg003(String p) { this.preg003 = p; }
    public String getPreg004() { return preg004; }
    public void setPreg004(String p) { this.preg004 = p; }
    public String getPreg005() { return preg005; }
    public void setPreg005(String p) { this.preg005 = p; }
    public String getPreg006() { return preg006; }
    public void setPreg006(String p) { this.preg006 = p; }
    public String getPreg007() { return preg007; }
    public void setPreg007(String p) { this.preg007 = p; }
    public String getPreg008() { return preg008; }
    public void setPreg008(String p) { this.preg008 = p; }
    public String getPreg009() { return preg009; }
    public void setPreg009(String p) { this.preg009 = p; }
    public String getPreg010() { return preg010; }
    public void setPreg010(String p) { this.preg010 = p; }
    public String getPreg011() { return preg011; }
    public void setPreg011(String p) { this.preg011 = p; }
    public String getPreg012() { return preg012; }
    public void setPreg012(String p) { this.preg012 = p; }
    public String getPreg013() { return preg013; }
    public void setPreg013(String p) { this.preg013 = p; }
    public String getPreg014() { return preg014; }
    public void setPreg014(String p) { this.preg014 = p; }
    public String getPreg015() { return preg015; }
    public void setPreg015(String p) { this.preg015 = p; }
    public String getPreg016() { return preg016; }
    public void setPreg016(String p) { this.preg016 = p; }
    public String getPreg017() { return preg017; }
    public void setPreg017(String p) { this.preg017 = p; }
    public String getPreg018() { return preg018; }
    public void setPreg018(String p) { this.preg018 = p; }
    public String getPreg019() { return preg019; }
    public void setPreg019(String p) { this.preg019 = p; }
    public String getPreg020() { return preg020; }
    public void setPreg020(String p) { this.preg020 = p; }
    public String getPreg021() { return preg021; }
    public void setPreg021(String p) { this.preg021 = p; }
    public String getPreg022() { return preg022; }
    public void setPreg022(String p) { this.preg022 = p; }
    public String getPreg023() { return preg023; }
    public void setPreg023(String p) { this.preg023 = p; }
    public String getPreg024() { return preg024; }
    public void setPreg024(String p) { this.preg024 = p; }
    public String getPreg025() { return preg025; }
    public void setPreg025(String p) { this.preg025 = p; }
    public String getPreg026() { return preg026; }
    public void setPreg026(String p) { this.preg026 = p; }
    public String getPreg027() { return preg027; }
    public void setPreg027(String p) { this.preg027 = p; }
    public String getPreg028() { return preg028; }
    public void setPreg028(String p) { this.preg028 = p; }
    public String getPreg029() { return preg029; }
    public void setPreg029(String p) { this.preg029 = p; }
    public String getPreg030() { return preg030; }
    public void setPreg030(String p) { this.preg030 = p; }
    public String getPreg031() { return preg031; }
    public void setPreg031(String p) { this.preg031 = p; }
    public String getPreg032() { return preg032; }
    public void setPreg032(String p) { this.preg032 = p; }
    public String getPreg033() { return preg033; }
    public void setPreg033(String p) { this.preg033 = p; }
    public String getPreg034() { return preg034; }
    public void setPreg034(String p) { this.preg034 = p; }
    public String getPreg035() { return preg035; }
    public void setPreg035(String p) { this.preg035 = p; }
    public String getPreg036() { return preg036; }
    public void setPreg036(String p) { this.preg036 = p; }
    public String getPreg037() { return preg037; }
    public void setPreg037(String p) { this.preg037 = p; }
    public String getPreg038() { return preg038; }
    public void setPreg038(String p) { this.preg038 = p; }
    public String getPreg039() { return preg039; }
    public void setPreg039(String p) { this.preg039 = p; }
    public String getPreg040() { return preg040; }
    public void setPreg040(String p) { this.preg040 = p; }
    public String getPreg041() { return preg041; }
    public void setPreg041(String p) { this.preg041 = p; }
    public String getPreg042() { return preg042; }
    public void setPreg042(String p) { this.preg042 = p; }
    public String getPreg043() { return preg043; }
    public void setPreg043(String p) { this.preg043 = p; }
    public String getPreg044() { return preg044; }
    public void setPreg044(String p) { this.preg044 = p; }
    public String getPreg045() { return preg045; }
    public void setPreg045(String p) { this.preg045 = p; }
    public String getPreg046() { return preg046; }
    public void setPreg046(String p) { this.preg046 = p; }
    public String getPreg047() { return preg047; }
    public void setPreg047(String p) { this.preg047 = p; }
    public String getPreg048() { return preg048; }
    public void setPreg048(String p) { this.preg048 = p; }
    public String getPreg049() { return preg049; }
    public void setPreg049(String p) { this.preg049 = p; }
    public String getPreg050() { return preg050; }
    public void setPreg050(String p) { this.preg050 = p; }
    public String getPreg051() { return preg051; }
    public void setPreg051(String p) { this.preg051 = p; }
    public String getPreg052() { return preg052; }
    public void setPreg052(String p) { this.preg052 = p; }
    public String getPreg053() { return preg053; }
    public void setPreg053(String p) { this.preg053 = p; }
    public String getPreg054() { return preg054; }
    public void setPreg054(String p) { this.preg054 = p; }
    public String getPreg055() { return preg055; }
    public void setPreg055(String p) { this.preg055 = p; }
    public String getPreg056() { return preg056; }
    public void setPreg056(String p) { this.preg056 = p; }
    public String getPreg057() { return preg057; }
    public void setPreg057(String p) { this.preg057 = p; }
    public String getPreg058() { return preg058; }
    public void setPreg058(String p) { this.preg058 = p; }
    public String getPreg059() { return preg059; }
    public void setPreg059(String p) { this.preg059 = p; }
    public String getPreg060() { return preg060; }
    public void setPreg060(String p) { this.preg060 = p; }
    public String getPreg061() { return preg061; }
    public void setPreg061(String p) { this.preg061 = p; }
    public String getPreg062() { return preg062; }
    public void setPreg062(String p) { this.preg062 = p; }
    public String getPreg063() { return preg063; }
    public void setPreg063(String p) { this.preg063 = p; }
    public String getPreg064() { return preg064; }
    public void setPreg064(String p) { this.preg064 = p; }
    public String getPreg065() { return preg065; }
    public void setPreg065(String p) { this.preg065 = p; }
    public String getPreg066() { return preg066; }
    public void setPreg066(String p) { this.preg066 = p; }
    public String getPreg067() { return preg067; }
    public void setPreg067(String p) { this.preg067 = p; }
    public String getPreg068() { return preg068; }
    public void setPreg068(String p) { this.preg068 = p; }
    public String getPreg069() { return preg069; }
    public void setPreg069(String p) { this.preg069 = p; }
    public String getPreg070() { return preg070; }
    public void setPreg070(String p) { this.preg070 = p; }
    public String getPreg071() { return preg071; }
    public void setPreg071(String p) { this.preg071 = p; }
    public String getPreg072() { return preg072; }
    public void setPreg072(String p) { this.preg072 = p; }
    public String getPreg073() { return preg073; }
    public void setPreg073(String p) { this.preg073 = p; }
    public String getPreg074() { return preg074; }
    public void setPreg074(String p) { this.preg074 = p; }
    public String getPreg075() { return preg075; }
    public void setPreg075(String p) { this.preg075 = p; }
    public String getPreg076() { return preg076; }
    public void setPreg076(String p) { this.preg076 = p; }
    public String getPreg077() { return preg077; }
    public void setPreg077(String p) { this.preg077 = p; }
    public String getPreg078() { return preg078; }
    public void setPreg078(String p) { this.preg078 = p; }
    public String getPreg079() { return preg079; }
    public void setPreg079(String p) { this.preg079 = p; }
    public String getPreg080() { return preg080; }
    public void setPreg080(String p) { this.preg080 = p; }
    public String getPreg081() { return preg081; }
    public void setPreg081(String p) { this.preg081 = p; }
    public String getPreg082() { return preg082; }
    public void setPreg082(String p) { this.preg082 = p; }
    public String getPreg083() { return preg083; }
    public void setPreg083(String p) { this.preg083 = p; }
    public String getPreg084() { return preg084; }
    public void setPreg084(String p) { this.preg084 = p; }
    public String getPreg085() { return preg085; }
    public void setPreg085(String p) { this.preg085 = p; }
    public String getPreg086() { return preg086; }
    public void setPreg086(String p) { this.preg086 = p; }
    public String getPreg087() { return preg087; }
    public void setPreg087(String p) { this.preg087 = p; }
    public String getPreg088() { return preg088; }
    public void setPreg088(String p) { this.preg088 = p; }
    public String getPreg089() { return preg089; }
    public void setPreg089(String p) { this.preg089 = p; }
    public String getPreg090() { return preg090; }
    public void setPreg090(String p) { this.preg090 = p; }
    public String getPreg091() { return preg091; }
    public void setPreg091(String p) { this.preg091 = p; }
    public String getPreg092() { return preg092; }
    public void setPreg092(String p) { this.preg092 = p; }
    public String getPreg093() { return preg093; }
    public void setPreg093(String p) { this.preg093 = p; }
    public String getPreg094() { return preg094; }
    public void setPreg094(String p) { this.preg094 = p; }
    public String getPreg095() { return preg095; }
    public void setPreg095(String p) { this.preg095 = p; }
    public String getPreg096() { return preg096; }
    public void setPreg096(String p) { this.preg096 = p; }
    public String getPreg097() { return preg097; }
    public void setPreg097(String p) { this.preg097 = p; }
    public String getPreg098() { return preg098; }
    public void setPreg098(String p) { this.preg098 = p; }
    public String getPreg099() { return preg099; }
    public void setPreg099(String p) { this.preg099 = p; }
    public String getPreg100() { return preg100; }
    public void setPreg100(String p) { this.preg100 = p; }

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
