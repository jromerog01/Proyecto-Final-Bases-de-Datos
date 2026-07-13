-- =======================================================
-- CONSULTAS SOLICITADAS EN EL CASO DE USO (15 EN TOTAL)
-- =======================================================


-- Consulta 1. 
-- Porcentaje de participantes que pertenece a cada equipo (Sabiduría, Instinto, Valor).
SELECT
    c.Equipo,
    COUNT(DISTINCT c.id_Individuo) AS total_participantes,
    ROUND(
        100.0 * COUNT(DISTINCT c.id_Individuo)
        / SUM(COUNT(DISTINCT c.id_Individuo)) OVER (),
        2
    ) AS porcentaje
FROM Cuenta_PokemonGO c
JOIN Registrador r
    ON r.id_Individuo = c.id_Individuo
WHERE r.esParticipante = TRUE
GROUP BY c.Equipo
ORDER BY c.Equipo;


-- Consulta 2. 
-- Generar un reporte de ingresos diarios.
SELECT
    e.Fecha::date AS dia,
    SUM(e.Ganancia) AS ingreso_total
FROM Evento e
GROUP BY e.Fecha::date
ORDER BY dia;


-- Consulta 3. 
-- Generar un reporte de ingresos semanales.
SELECT
    date_trunc('week', e.Fecha)::date AS semana,
    SUM(e.Ganancia) AS ingreso_total
FROM Evento e
GROUP BY date_trunc('week', e.Fecha)
ORDER BY semana;


-- Consulta 4. Generar un reporte de ingresos mensuales.
SELECT
    date_trunc('month', e.Fecha)::date AS mes,
    SUM(e.Ganancia) AS ingreso_total
FROM Evento e
GROUP BY date_trunc('month', e.Fecha)
ORDER BY mes;


-- Consulta 5. 
-- Consultar las ventas realizadas por un vendedor específico.
SELECT
    v.id_Individuo      AS id_vendedor,
    v.Nombre,
    v.Apellido_Paterno,
    v.Apellido_Materno,
    e.id_Evento,
    e.Fecha,
    co.Nombre           AS producto,
    q.origen_compra,
    q.cantidad,
    q.cantidad * co.Precio_sinIVA * 1.16 AS total_linea
FROM Vendedor v
JOIN (
    -- Compras de PARTICIPANTES
    SELECT
        cp.id_Vendedor        AS id_Vendedor,
        cp.id_Evento,
        cp.id_Comida,
        cp.Cantidad,
        'participante'::text  AS origen_compra
    FROM Comprar_Participante cp

    UNION ALL

    -- Compras de VISITANTES
    SELECT
        cv.id_Individuo       AS id_Vendedor,  -- <- AQUÍ estaba el problema
        cv.id_Evento,
        cv.id_Comida,
        cv.Cantidad,
        'visitante'::text     AS origen_compra
    FROM Comprar_Visitante cv
) q
    ON q.id_Vendedor = v.id_Individuo
JOIN Comida co
    ON co.id_Comida = q.id_Comida
JOIN Evento e
    ON e.id_Evento = q.id_Evento
WHERE v.id_Individuo = 99
ORDER BY e.Fecha, producto;



-- Consulta 6. 
-- Identificar qué participantes tienen más de una cuenta de Pokémon Go registrada.
SELECT
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    r.Apellido_Materno,
    COUNT(*) AS total_cuentas
FROM Cuenta_PokemonGO c
JOIN Registrador r
    ON r.id_Individuo = c.id_Individuo
WHERE r.esParticipante = TRUE
GROUP BY
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    r.Apellido_Materno
HAVING COUNT(*) > 1
ORDER BY total_cuentas DESC, r.id_Individuo;


-- Consulta 7.
-- Consultar cuáles fueron los enfrentamientos registrados.
SELECT
    pe.id_Pelea,
    pe.id_Torneo,
    pe.Fase,
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    r.Apellido_Materno,
    ep.id_Equipo
FROM Pelea pe
JOIN Participar_Pelea pp
    ON pp.id_Pelea = pe.id_Pelea
JOIN Equipo_Pokemon ep
    ON ep.id_Equipo = pp.id_Equipo
   AND ep.id_Individuo = pp.id_Individuo
JOIN Registrador r
    ON r.id_Individuo = ep.id_Individuo
ORDER BY pe.id_Torneo, pe.id_Pelea, ep.id_Equipo;

-- Consulta 7.1.
-- Determinar quién ganó cada enfrentamiento.
SELECT
    pe.id_Torneo,
    pe.id_Pelea,
    pe.Fase,
    pe.Ganador,
    pe.Perdedor
FROM Pelea pe
ORDER BY pe.id_Torneo, pe.id_Pelea;


-- Consulta 8.
-- Especificar que especies de pokemon fueron mas utilizadas en los torneos de pelea
select 
	p.especie, count(*) as total_usos
from 
	torneo_pelea tp natural join pelea pe natural join participar_pelea pp natural join pokemon p 
group by 
	p.especie order by total_usos desc;

 
-- Consulta 9.
-- Verificar que participantes llegaron a todas las locaciones (CU, RECTORIA UNIVERSUM)
select
	r.id_individuo,
	r.nombre,
	r.apellido_paterno
from registrador r 
inner join 
	distancia_recorrida dr on r.id_individuo = dr.id_individuo
where r.esparticipante = true
group by
	r.id_individuo,
	r.nombre,
	r.apellido_paterno
having count(distinct dr."checkpoint" ) = 3;


-- Consulta 10. 
-- Contar cuantos registros se hicieron por locación y en que horarios
select 
	dr."checkpoint",
	dr.hora,count(*) as total
from 
	distancia_recorrida dr
group by 
	"checkpoint", dr.hora
order by 
	dr."checkpoint",dr.hora;


-- Consulta 11.
-- Identificar en que horarios se registraron mas capturas
select 
	c.hora,
	count(*) as capturas_realizadas
from 
	captura c
group by 
	c.hora
order by 
	capturas_realizadas desc;


-- Consulta 12.
-- Calcular cual fue la ganancia total por ventas
select 
	sum(e.ganancia) as total_ganancia_ventas
from 
	evento e;


-- Consulta 13.
-- Cuanto se debe pagar a cada encargado de registro segun personas registradas
with tabla_registrados as(
	select 
		ip.id_registrador, 
		count(*) as registrados 
	from 
		inscribir_participante ip
	group by ip.id_registrador)
select 
	id_individuo, 
	(registrados*50) as total 
from 
	tabla_registrados 
inner join 
	registrador r on tabla_registrados.id_registrador = r.id_individuo;


-- Consulta 14.
-- Obtener la edad promedio de los visitantes 
select 
	avg(extract(year from age(current_date, fecha_nacimiento))) as edad_promedio_visitantes 
from visitante;


-- Consulta 15.
-- Consultar quienes fueron los ganadores de cada torneo y qué premios recibieron
with ganadoresshinys as (
    select distinct on (id_torneo)
        id_individuo,
        id_torneo,
        count(*) as total_capturas
    from captura
    group by id_individuo, id_torneo
    order by id_torneo, total_capturas desc
),
ganadoresdistancia as (
    select distinct on (id_torneo)
        id_torneo,
        id_individuo,
        sum(distancia) as total_distancia
    from distancia_recorrida
    group by id_torneo, id_individuo
    order by id_torneo, total_distancia desc
),
ganadorespelea as (
    select 
        ganador::integer as id_individuo 
    from pelea 
    where fase = 'final'
),
todoslosganadores as (
    select id_individuo, 'torneo de shinys' as categoria from ganadoresshinys
    union all
    select id_individuo, 'torneo de distancia' as categoria from ganadoresdistancia
    union all
    select id_individuo, 'torneo de pelea' as categoria from ganadorespelea
)
select 
    tg.id_individuo,
    i.nombre,
    tg.categoria,
    5000 as premio
from todoslosganadores tg
join registrador i on tg.id_individuo = i.id_individuo;



-- ===========================================
-- CONSULTAS PROPIAS (15 EN TOTAL)
-- ===========================================


-- Consulta 16.
-- Obtener el ranking de participantes según el número total de Pokémon shiny capturados en los torneos de shinies, indicando 
-- también su equipo de Pokémon Go y cuántas especies distintas capturó.
SELECT
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    LOWER(cpg.Equipo) AS equipo,
    COUNT(*) AS total_shinies,
    COUNT(DISTINCT p.Especie) AS especies_distintas
FROM Captura c
JOIN Pokemon p
  ON c.id_Pokemon = p.id_Pokemon
JOIN Registrador r
  ON c.id_Individuo = r.id_Individuo
LEFT JOIN Cuenta_PokemonGO cpg
  ON cpg.id_Individuo = r.id_Individuo
WHERE p.Shiny = TRUE
GROUP BY r.id_Individuo, r.Nombre, r.Apellido_Paterno, LOWER(cpg.Equipo)
ORDER BY total_shinies DESC, especies_distintas DESC, r.id_Individuo;


-- Consulta 17.
-- Listar, para cada participante del torneo de distancia, la distancia total recorrida y cuántos checkpoints distintos visitó, 
-- ordenando de mayor a menor distancia.
SELECT
    dr.id_Torneo,
    e.No_Edicion,
    dr.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    SUM(dr.Distancia) AS distancia_total,
    COUNT(DISTINCT dr.Checkpoint) AS checkpoints_visitados
FROM Distancia_Recorrida dr
JOIN Torneo_Distancia td
  ON dr.id_Torneo = td.id_Torneo
JOIN Evento e
  ON td.id_Evento = e.id_Evento
JOIN Registrador r
  ON dr.id_Individuo = r.id_Individuo
GROUP BY
    dr.id_Torneo, e.No_Edicion,
    dr.id_Individuo, r.Nombre, r.Apellido_Paterno
HAVING SUM(dr.Distancia) > 0
ORDER BY dr.id_Torneo, distancia_total DESC;


-- Consulta 18.
-- Obtener, para cada evento y cada facultad de la UNAM, cuántos participantes asistieron, considerando solo personas marcadas 
-- como participantes.
SELECT
    e.id_Evento,
    e.No_Edicion,
    e.Fecha,
    r.Facultad,
    COUNT(DISTINCT ap.id_Individuo) AS total_participantes
FROM Evento e
JOIN Asistir_Participante ap
      ON ap.id_Evento = e.id_Evento
JOIN Registrador r
      ON r.id_Individuo = ap.id_Individuo
WHERE r.esParticipante = TRUE
GROUP BY
    e.id_Evento,
    e.No_Edicion,
    e.Fecha,
    r.Facultad
ORDER BY
    e.Fecha,
    r.Facultad;


-- Consulta 19.
-- Calcular, para cada vendedor y método de pago, el total vendido (sin IVA y con IVA) considerando compras de participantes y 
-- visitantes, y el porcentaje que representa sobre el total global.
WITH ventas_unificadas AS (
    SELECT
        cp.id_Vendedor     AS id_vendedor,
        LOWER(cp.Metodo_Pago) AS metodo_pago,
        cp.Cantidad * c.Precio_sinIVA AS total_linea
    FROM Comprar_Participante cp
    JOIN Comida c
      ON cp.id_Comida = c.id_Comida

    UNION ALL

    SELECT
        cv.id_Individuo    AS id_vendedor,
        LOWER(cv.Metodo_Pago) AS metodo_pago,
        cv.Cantidad * c.Precio_sinIVA AS total_linea
    FROM Comprar_Visitante cv
    JOIN Comida c
      ON cv.id_Comida = c.id_Comida
)
SELECT
    v.id_Individuo AS id_vendedor,
    v.Nombre,
    v.Apellido_Paterno,
    metodo_pago,
    SUM(total_linea)              AS total_sin_iva,
    SUM(total_linea) * 1.16       AS total_con_iva,
    ROUND(
      100.0 * SUM(total_linea)
      / SUM(SUM(total_linea)) OVER (),
      2
    ) AS porcentaje_del_total
FROM ventas_unificadas vu
JOIN Vendedor v
  ON v.id_Individuo = vu.id_vendedor
GROUP BY v.id_Individuo, v.Nombre, v.Apellido_Paterno, metodo_pago
ORDER BY total_sin_iva DESC;


-- Consulta 20.
-- Para cada registrador, indicar cuántas personas inscribió y cuántas de esas personas realmente asistieron al evento (al menos una vez).
SELECT
    reg.id_Individuo AS id_registrador,
    reg.Nombre,
    reg.Apellido_Paterno,
    COUNT(DISTINCT ip.id_Participante) AS total_inscritos,
    COUNT(DISTINCT ap.id_Individuo)    AS inscritos_que_asistieron
FROM Registrador reg
LEFT JOIN Inscribir_Participante ip
  ON reg.id_Individuo = ip.id_Registrador
LEFT JOIN Asistir_Participante ap
  ON ip.id_Participante = ap.id_Individuo
GROUP BY reg.id_Individuo, reg.Nombre, reg.Apellido_Paterno
HAVING COUNT(ip.id_Participante) > 0
ORDER BY total_inscritos DESC, reg.id_Individuo;


-- Consulta 21.
-- Obtener un ranking de equipos Pokémon por participante, mostrando para cada equipo el número de pokémon, el CP promedio y el CP total, 
-- segmentado por la facción de Pokémon Go (Sabiduría/Instinto/Valor).
SELECT
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    r.Apellido_Materno,
    c.Equipo              AS faccion,
    ep.id_Equipo,
    COUNT(p.id_Pokemon)   AS num_pokemones,
    ROUND(AVG(p.Puntos_Combate), 2) AS promedio_cp,
    SUM(p.Puntos_Combate) AS total_cp
FROM Registrador r
JOIN Cuenta_PokemonGO c
      ON c.id_Individuo = r.id_Individuo
JOIN Equipo_Pokemon ep
      ON ep.id_Individuo = r.id_Individuo
JOIN Pokemon p
      ON p.id_Equipo    = ep.id_Equipo
     AND p.id_Individuo = ep.id_Individuo
WHERE r.esParticipante = TRUE
GROUP BY
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    r.Apellido_Materno,
    c.Equipo,
    ep.id_Equipo
ORDER BY
    promedio_cp DESC,
    total_cp DESC;


-- Consulta 22.
-- Identificar a los participantes que compitieron en al menos dos tipos distintos de torneo (shinies, distancia y pelea) e indicar en cuáles participaron.
WITH participantes_torneos AS (
    SELECT id_Individuo, 'shinys'    AS tipo
    FROM Captura
    GROUP BY id_Individuo

    UNION
    SELECT id_Individuo, 'distancia' AS tipo
    FROM Distancia_Recorrida
    GROUP BY id_Individuo

    UNION
    SELECT id_Individuo, 'pelea'     AS tipo
    FROM Participar_Pelea
    GROUP BY id_Individuo
)
SELECT
    r.id_Individuo,
    r.Nombre,
    r.Apellido_Paterno,
    STRING_AGG(DISTINCT pt.tipo, ', ' ORDER BY pt.tipo) AS torneos_en_los_que_participa,
    COUNT(DISTINCT pt.tipo) AS cantidad_torneos_distintos
FROM participantes_torneos pt
JOIN Registrador r
  ON r.id_Individuo = pt.id_Individuo
GROUP BY r.id_Individuo, r.Nombre, r.Apellido_Paterno
HAVING COUNT(DISTINCT pt.tipo) >= 2
ORDER BY cantidad_torneos_distintos DESC, r.id_Individuo;


-- Consulta 23.
-- Determinar la efectividad de las especies en combate (Win Rate)
select
	p.especie,
	count(*) as total_combates,
	sum(case
		when pe.ganador = cast(pp.id_individuo as varchar) then 1
		else 0
	end) as total_victorias,
	round(
		(sum(case when pe.ganador = cast(pp.id_individuo as varchar) then 1.0 else 0.0 end) / count(*)) * 100,
		2) as porcentaje_efectividad
from
	participar_pelea pp 
inner join 
	pelea pe on pp.id_pelea = pe.id_pelea
inner join
	pokemon p on pp.id_equipo = p.id_equipo and pp.id_individuo = p.id_individuo 
group by
	p.especie
having
	count(*) >= 5
order by
	porcentaje_efectividad desc;


-- Consulta 24.
-- Consultar a los mejores vendedores de comida y sus ganancias
select
	v.id_individuo,
	r.nombre,
	r.apellido_paterno,
	v.ganancia
from
	vendedor v
inner join
	registrador r on r.id_individuo = v.id_individuo 
order by 
	v.ganancia desc;


-- Consulta 25.
-- Que productos de la tabla comida no registraron ninguna venta durante el primer evento
select 
	c.id_comida, nombre
from
	comida c
left join
	(
		select id_comida from comprar_visitante where id_evento = 1
		union all
		select id_comida from comprar_participante where id_evento = 1
	) as ventas_evento  on c.id_comida = ventas_evento.id_comida
where
	ventas_evento.id_comida is null;


-- Consulta 26.
-- Niveles promedio de los equipo de pokemongo
select
	equipo,
	round(avg(nivel_entrenador), 0) as nivel_promedio
from
	cuenta_pokemongo cp
group by 
	equipo
order by
	nivel_promedio desc;


-- Consulta 27.
-- Porcentaje de shinys por especie
select
    especie,
    count(*) as total_especie,
    sum(case when shiny = true then 1 else 0 end) as total_shinys,
    round((sum(case when shiny = true then 1.0 else 0.0 end) / count(*)) * 100, 2) as porcentaje_shiny
from
    pokemon
group by
    especie
having
    count(*) > 5
order by
    porcentaje_shiny desc;


-- Consulta 28.
-- Productos perecederos que caducan en 2026
select
	c.id_comida, 
    c.nombre as producto,
    c.fecha_caducidad
from
    comida c
where
    c.esperecedero = true
    and c.fecha_caducidad between current_date and ('2026-12-31')
order by
    c.fecha_caducidad;
	

-- Consulta 29.
-- Tipos de comida que más compraron los visitantes y participantes
select
  c.nombre,
  count(*) as cantidad_vendida
from comida c
natural join
	(
  		select id_comida
  		from comprar_visitante
  		where cantidad >= 5
  		union all
  		select id_comida
  		from comprar_participante
  		where cantidad >= 5
	) as ventas
group by c.nombre
order by cantidad_vendida desc;


-- Consulta 30.
-- Cantidad de estudiantes participantes por carrera
select
    carrera,
    count(id_individuo) as total_participantes
from
    registrador
where
    esparticipante = true
    and carrera is not null
group by
    carrera
having
    count(id_individuo) > 5
order by
    total_participantes desc;

-- Consulta 31
-- Entrenadores con su equipo de pokemongo con equipo pokemon con pc superior al promedio
select
    r.nombre,
    r.apellido_paterno,
    cpg.equipo,
    avg(p.puntos_combate) as pc_promedio_equipo,
    count(distinct pp.id_pelea) as total_peleas_participadas
from
    participar_pelea pp
inner join
    pokemon p on pp.id_equipo = p.id_equipo and pp.id_individuo = p.id_individuo
inner join
    registrador r on pp.id_individuo = r.id_individuo
inner join
    cuenta_pokemongo cpg on pp.id_individuo = cpg.id_individuo
group by
    r.id_individuo,
    r.nombre,
    r.apellido_paterno,
    cpg.equipo
having
    avg(p.puntos_combate) > (
        select avg(puntos_combate) from pokemon
    )
order by
    pc_promedio_equipo desc;