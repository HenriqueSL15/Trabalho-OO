package controlegastos.modelo;

public enum Categoria {
        SALARIOS(TipoDeCategoria.RECEITA, 1, "Salários"),
        HONORARIOS(TipoDeCategoria.RECEITA, 2, "Honorários"),
        RENDIMENTOS(TipoDeCategoria.RECEITA, 3, "Rendimentos"),
        OUTRAS_RECEITAS(TipoDeCategoria.RECEITA, 4, "Outras receitas"),

        MORADIA(TipoDeCategoria.DESPESA, 5, "Moradia"),
        LUZ(TipoDeCategoria.DESPESA, 6, "Luz"),
        AGUA(TipoDeCategoria.DESPESA, 7, "Água"),
        COMUNICACOES(TipoDeCategoria.DESPESA, 8, "Comunicações"),
        ALIMENTACAO(TipoDeCategoria.DESPESA, 9, "Alimentação"),
        TRANSPORTE(TipoDeCategoria.DESPESA, 10, "Transporte"),
        SAUDE(TipoDeCategoria.DESPESA, 11, "Saúde"),
        EDUCACAO(TipoDeCategoria.DESPESA, 12, "Educação"),
        LAZER(TipoDeCategoria.DESPESA, 13, "Lazer"),
        OUTRAS_DESPESAS(TipoDeCategoria.DESPESA, 14, "Outras despesas");

        private final TipoDeCategoria tipoDeCategoria;
        private final int ID;
        private final String desc;

        Categoria(TipoDeCategoria tipoDeCategoria, int id, String desc) {
            this.tipoDeCategoria = tipoDeCategoria;
            this.ID = id;
            this.desc = desc;
        }

        public TipoDeCategoria getTipoDeCategoria() {
            return tipoDeCategoria;
        }

        public int getID() {
            return ID;
        }

        // Polimorfismo de sobrescrita
        @Override 
        public String toString(){
            return desc;
        }

        public static Categoria buscarPorId(int id) {
            for (Categoria c : Categoria.values()) {
                if (c.getID() == id) {
                    return c;
                }
            }
            throw new IllegalArgumentException("Nenhuma categoria encontrada com o ID: " + id);
        }
}
