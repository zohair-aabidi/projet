import { useState, useEffect } from 'react'


function Employees() {
    const [nom, setNom] = useState('');
    const employees = [
        { id: 1, name: 'test1', email: 'tes1@mail.com' },
        { id: 2, name: 'test2', email: 'test2@mail.com' },
        { id: 3, name: 'test3', email: 'test3@mail.com' },
        { id: 4, name: 'test4', email: 'test4@mail.com' },
    ];
    const [data, setData] = useState(employees);

    // useEffect(() => {
        //     fetch('api/employees')
        //         .then((data) => data.json())
        //         .then((json) => setData(json))
        // }, [])
        
    const afficher = () => {

        const datas = employees.filter((elm) => elm.name == nom )
        setData(datas);
    }

    const reset = () => {
        setData(employees);
        setNom('');
    }

    return (    
        <>
            <h1>Employees List</h1>
            <span>
                Filter: 
                <input type="text" value={nom} onChange={(e) => setNom(e.target.value)} />
                <button onClick={afficher}>Filtrer</button>
                <button onClick={reset}>Reset</button>
                
            </span>
            <ul>
                {data.map((employee) => (
                    <li key={employee.id}>
                        Nom : {employee.name} - Mail : {employee.email}
                    </li>
                ))}
            </ul>
        </>
    )
}

export default Employees;