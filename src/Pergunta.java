    import java.util.List;

    public class Pergunta {
        private String enunciado;
        private List<String> opcoes;
        private int respostaCorreta;
        private String tipo; // "Java", "Marvel" ou "Codigo"

        public Pergunta(String enunciado, List<String> opcoes, int respostaCorreta, String tipo) {
            this.enunciado = enunciado;
            this.opcoes = opcoes;
            this.respostaCorreta = respostaCorreta;
            this.tipo = tipo;
        }

        public boolean verificarResposta(int respostaUsuario) {
            return respostaUsuario == respostaCorreta;
        }

        public String getEnunciado() {
            return enunciado;
        }

        public List<String> getOpcoes() {
            return opcoes;
        }

        public String getTipo() {
            return tipo;
        }
    }