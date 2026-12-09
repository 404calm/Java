public class Fecha {
    private int dia, mes, ano;

    public Fecha(int ano, int mes, int dia){
        //VERIFICACION CON SETTERS AL CARGAR PREVIO
        /*this.ano = ano;
        this.mes = mes;
        this.dia = dia;*/
        setAno(ano);
        setMes(mes);
        setDia(dia);
    }
    //SETTERS
    public void setAno(int ano){
        //Checar si es bisiesto if (xcondicion ) es bisiesto 
        this.ano = ano;
    }
    public void setMes(int mes){
        if(mes >0 && mes <=12){
            this.mes = mes;
        } else {
            System.out.println("Error mes");
        }
    }
    public void setDia(int dia){
        int mes = getMes();
        switch (mes) {
            case 2:
                int ano = getAno();
                boolean bisiesto = ((ano % 4 == 0 && ano % 100 != 0)|| (ano % 400 == 0));
                if (bisiesto){
                    if(dia > 0 && dia <= 29){
                        this.dia = dia;
                    } else{
                    System.out.println("Error era bisiesto");
                    }
                } else {
                    if(dia > 0 && dia <= 28){
                        this.dia = dia;
                    }else{
                    System.out.println("Error no era bisiesto");
                    }
                }
                break;
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                if (dia > 0 && dia <= 31){
                    this.dia = dia;
                } else {
                    System.out.println("Error 31");
                }
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                if(dia > 0 && dia <= 30){
                this.dia =dia;
                } else{
                    System.out.println("Error 30");
                }
                break;
            default:
                break;
        }
    }
    
    
    //GETTERS
    public int getDia(){
        return dia;
    }
    public int getMes(){
        return mes;
    }
    public int getAno(){
        return ano;
    }
    //metodos propios
    public void setNuevaFecha(int aaaa, int mm, int dd){
        setAno(aaaa);
        setMes(mm);
        setDia(dd);
    }
    
    public boolean comparar(Fecha fecha){
        if (ano == fecha.ano && mes ==fecha.mes && dia == fecha.dia)
            return true;
        else return false;
    }

    @Override
    public String toString(){
        String infoFecha = ano + "/" + mes+"/" + dia;
        return infoFecha;
    }


}
