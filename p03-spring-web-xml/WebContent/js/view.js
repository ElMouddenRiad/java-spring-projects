
function printAuthors(authors,id){
	let content = `
		<h1>Liste des auteurs (${authors.length}) </h1>
		<table class='data-table'>
			<tr> <th>Id</th> <th>Nom</th> <th>Annee</th>  </tr>
	`;
	
	for(let author of authors ){
		content +=`
		<tr> 
				<td>${author.id}</td> 
				<td>${author.name}</td> 
				<td>${author.yearBorn}</td> 
		</tr>
		`
	}
	
	content += '</table>';
	
	document.getElementById(id).innerHTML = content;
	
}


function printError(err,id){
	
}