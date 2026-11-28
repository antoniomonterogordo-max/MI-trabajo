print "¿Lleva el carnet (true/false)? "
lleva_carnet = gets.chomp == 'true'
print "Puntos actuales: "
puntos_carnet = gets.chomp.to_i
print "Tasa de alcoholemia: "
alcoholemia = gets.chomp.to_f
print "Tipo de infraccion (1-6): "
tipo_infraccion = gets.chomp.to_i

multa_total = 0
puntos_retirados = 0

if tipo_infraccion == 1
  puntos_retirados = 6; multa_total = 200
elsif tipo_infraccion == 2
  puntos_retirados = 4; multa_total = 200
elsif tipo_infraccion == 3
  puntos_retirados = 4; multa_total = 200
elsif tipo_infraccion == 4
  puntos_retirados = 6; multa_total = 500
elsif tipo_infraccion == 5
  puntos_retirados = 6; multa_total = 500
elsif tipo_infraccion == 6
  puntos_retirados = 4; multa_total = 200
end

multa_total += 100 unless lleva_carnet
if alcoholemia > 0.5
  puntos_retirados += 6; multa_total += 1000
elsif alcoholemia > 0.25
  puntos_retirados += 4; multa_total += 500
end

puts "Puntos retirados: #{puntos_retirados}"
puts "Multa total: #{multa_total} euros"