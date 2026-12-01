package controlegastos.modelo;

public enum Categoria {
        Salarios(TipoDeCategoria.RECEITA, 1),
        Honorarios(TipoDeCategoria.RECEITA, 2),
        Rendimentos(TipoDeCategoria.RECEITA, 3),
        Moradia(TipoDeCategoria.DESPESA, 4),
        Luz(TipoDeCategoria.DESPESA, 5),
        Agua(TipoDeCategoria.DESPESA, 6),
        Comunicacoes(TipoDeCategoria.DESPESA, 7),
        Alimentacao(TipoDeCategoria.DESPESA, 8),
        Transporte(TipoDeCategoria.DESPESA, 9),
        Saude(TipoDeCategoria.DESPESA, 10),
        Educacao(TipoDeCategoria.DESPESA, 11),
        Lazer(TipoDeCategoria.DESPESA, 12);

        private final TipoDeCategoria tipoDeCategoria;
        private final int ID;

        Categoria(TipoDeCategoria tipoDeCategoria, int id) {
            this.tipoDeCategoria = tipoDeCategoria;
            this.ID = id;
        }

        public TipoDeCategoria getTipoDeCategoria() {
            return tipoDeCategoria;
        }

        public int getID() {
            return ID;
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
