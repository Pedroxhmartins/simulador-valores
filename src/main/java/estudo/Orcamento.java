package estudo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Valores não negativos, com duas casas decimais por parcela. */
public record Orcamento(BigDecimal base, BigDecimal adicional) {
    public Orcamento {
        base = parcela(base);
        adicional = parcela(adicional);
    }

    private static BigDecimal parcela(BigDecimal valor) {
        Objects.requireNonNull(valor, "Valor obrigatório");
        if (valor.signum() < 0) throw new IllegalArgumentException("Valor negativo");
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    public static Orcamento iniciar(String base) {
        return new Orcamento(new BigDecimal(base), BigDecimal.ZERO);
    }

    public Orcamento substituirBase(String valor) {
        return new Orcamento(new BigDecimal(valor), adicional);
    }

    public Orcamento definirAdicional(String valor) {
        BigDecimal extra = valor == null || valor.isBlank()
                ? BigDecimal.ZERO : new BigDecimal(valor);
        return new Orcamento(base, extra);
    }

    public BigDecimal total() {
        return base.add(adicional);
    }

    public String memoria() {
        return "Base " + base.toPlainString() + " + adicional "
                + adicional.toPlainString() + " = " + total().toPlainString();
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            Orcamento inicio = iniciar("100");
            Orcamento comExtra = inicio.definirAdicional("20");
            System.out.println("Substituir | " + inicio.substituirBase("20").memoria());
            System.out.println("Adicionar  | " + comExtra.memoria());
            System.out.println("Editar     | " + comExtra.definirAdicional("15").memoria());
            return;
        }
        if (args.length != 3) {
            throw new IllegalArgumentException("Use: BASE substituir|adicionar VALOR");
        }
        Orcamento inicial = iniciar(args[0]);
        Orcamento finalizado = switch (args[1]) {
            case "substituir" -> inicial.substituirBase(args[2]);
            case "adicionar" -> inicial.definirAdicional(args[2]);
            default -> throw new IllegalArgumentException("Operação não reconhecida");
        };
        System.out.println(args[1] + " | " + finalizado.memoria());
    }
}
