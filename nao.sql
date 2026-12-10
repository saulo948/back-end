create database loja_de_caixao;
use loja_de_caixao;

create table produtos(
  id_produto int primary key,
  nome varchar(100) not null,
  categoria varchar(50) not null, 
  preco numeric(10,2) not null,
  quantidade int not null
);

insert into produto (id_produto, nome, categoria, preco, quantidade)
values (1, 'teclado', "perifericos", 100.00,10),
       (2, "mouse", "perifericos", 50.00,20),
       (3, "monitoy", "monitores", 800.00, 5),
       (4, "notbook", "computadores", 3000.00, 3),
       (5, "webcam", "perifericos", 150.00, 12);

select * from produtos;
select * from produto here preco > 100;
select nome, preco from produtos where, categoria = "perifericos";

count contar registros
sum somar valores
avg calcular medias
max identificar o maior valores
min identificar o menor valores

select cont (*) from produtos
select cont (nome) from produto;
select sum (quanidade) from produto;
select avg(preco) from produtos;
select max (preco) from produtos;
 
 select count(*) as total_produtos from produtos;
 sum (quantidade) as total_estoque,
 avg(preco) as preco_medio,
 max (preco) as maior_preco,
 min (preco) as menor_preco
 from produtos;

 select nome, preco, quantidade,
 preco * quantidade as valor_total
 from produto;

 select sum(preco * quantidade) as valor_estoque from produto;