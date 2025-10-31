(ns imc.core)


"imc = (peso / (altura²))
ABAIXO DE 18,5: PESO BAIXO
ENTRE 18,5 A 24,9 PESO IDEAL
ACIMA DE 24,9 : ESTÁ ACIMA DO PESO"

"DADO UM PESO E ALTURA DE UMA PESSOA, RETORNAS O INDICADOR DE SEU
IMC (INDICE DE MASSA CORPORAL)"

(defn- valor-imc [peso altura] (/ peso (* altura altura)))

(defn indicador-imc [peso altura]
  (let [resultado-calculo-imc (valor-imc peso altura)]
        (if (< resultado-calculo-imc 18.5)
          :baixo-peso

          (if (< resultado-calculo-imc 24.9)
            :peso-ideal
            :acima-peso))))

(indicador-imc 80 1.80)


