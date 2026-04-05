package org.example;

public class Cusos {
    class Curso {
        private String codigo;
        private String nome;
        private int chTotal;
        private int duracao;
        private String tipoDuracao; // "trimestral", "semestral" ou "anual"
        private String modalidade;  // "presencial" ou "EAD"
        private String status;      // "ativo" ou "inativo"

        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public int getChTotal() { return chTotal; }
        public void setChTotal(int chTotal) { this.chTotal = chTotal; }

        public int getDuracao() { return duracao; }
        public void setDuracao(int duracao) { this.duracao = duracao; }

        public String getTipoDuracao() { return tipoDuracao; }
        public void setTipoDuracao(String tipoDuracao) { this.tipoDuracao = tipoDuracao; }

        public String getModalidade() { return modalidade; }
        public void setModalidade(String modalidade) { this.modalidade = modalidade; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }


    class CursoTecnico {
        private String codigo;
        private String nome;
        private int chTotal;
        private int duracao;
        private String tipoDuracao;
        private String modalidade;
        private String status;
        private String eixoTecnologico;
        private int chEstagio;

        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public int getChTotal() { return chTotal; }
        public void setChTotal(int chTotal) { this.chTotal = chTotal; }

        public int getDuracao() { return duracao; }
        public void setDuracao(int duracao) { this.duracao = duracao; }

        public String getTipoDuracao() { return tipoDuracao; }
        public void setTipoDuracao(String tipoDuracao) { this.tipoDuracao = tipoDuracao; }

        public String getModalidade() { return modalidade; }
        public void setModalidade(String modalidade) { this.modalidade = modalidade; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getEixoTecnologico() { return eixoTecnologico; }
        public void setEixoTecnologico(String eixoTecnologico) { this.eixoTecnologico = eixoTecnologico; }

        public int getChEstagio() { return chEstagio; }
        public void setChEstagio(int chEstagio) { this.chEstagio = chEstagio; }
    }


    class CursoGraduacao {
        private String codigo;
        private String nome;
        private int chTotal;
        private int duracao;
        private String tipoDuracao;
        private String modalidade;
        private String status;
        private String tipo; // "bacharelado", "licenciatura" ou "tecnologico"
        private boolean tccObrigatorio;

        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public int getChTotal() { return chTotal; }
        public void setChTotal(int chTotal) { this.chTotal = chTotal; }

        public int getDuracao() { return duracao; }
        public void setDuracao(int duracao) { this.duracao = duracao; }

        public String getTipoDuracao() { return tipoDuracao; }
        public void setTipoDuracao(String tipoDuracao) { this.tipoDuracao = tipoDuracao; }

        public String getModalidade() { return modalidade; }
        public void setModalidade(String modalidade) { this.modalidade = modalidade; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getTipo() { return tipo; }
        public void setTipo(String tipo) { this.tipo = tipo; }

        public boolean isTccObrigatorio() { return tccObrigatorio; }
        public void setTccObrigatorio(boolean tccObrigatorio) { this.tccObrigatorio = tccObrigatorio; }
    }


    class CursoPosGraduacao {
        private String codigo;
        private String nome;
        private int chTotal;
        private int duracao;
        private String tipoDuracao;
        private String modalidade;
        private String status;
        private String tipo; // "lato sensu" ou "stricto sensu"
        private String areaPesquisa;

        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }

        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }

        public int getChTotal() { return chTotal; }
        public void setChTotal(int chTotal) { this.chTotal = chTotal; }

        public int getDuracao() { return duracao; }
        public void setDuracao(int duracao) { this.duracao = duracao; }

        public String getTipoDuracao() { return tipoDuracao; }
        public void setTipoDuracao(String tipoDuracao) { this.tipoDuracao = tipoDuracao; }

        public String getModalidade() { return modalidade; }
        public void setModalidade(String modalidade) { this.modalidade = modalidade; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public String getTipo() { return tipo; }
        public void setTipo(String tipo) { this.tipo = tipo; }

        public String getAreaPesquisa() { return areaPesquisa; }
        public void setAreaPesquisa(String areaPesquisa) { this.areaPesquisa = areaPesquisa; }
    }
}
