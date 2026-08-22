import { useCallback, useMemo, useState } from 'react'
import './App.css'

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080'

function formatYen(value) {
  return new Intl.NumberFormat('ja-JP', {
    style: 'currency',
    currency: 'JPY',
    maximumFractionDigits: 0,
  }).format(value ?? 0)
}

function App() {
  const [keyword, setKeyword] = useState('')
  const [dashboard, setDashboard] = useState(null)
  const [loading, setLoading] = useState(false)
  const [error, setError] = useState('')

  const query = useMemo(() => keyword.trim(), [keyword])

  const loadDashboard = useCallback(async (showLoading = true) => {
    if (showLoading) {
      setLoading(true)
      setError('')
    }

    try {
      const params = new URLSearchParams({ keyword: query })
      const response = await fetch(`${API_BASE_URL}/api/dashboard?${params.toString()}`)
      if (!response.ok) {
        throw new Error(`Request failed (${response.status})`)
      }

      const payload = await response.json()
      setDashboard(payload)
    } catch (err) {
      setError(err.message)
      setDashboard(null)
    } finally {
      setLoading(false)
    }
  }, [query])


  const onSubmit = (event) => {
    event.preventDefault()
    loadDashboard(true)
  }

  return (
    <main className="dashboard">
      <h1>Yahoo Auction Bidding Dashboard</h1>
      <p>Track interested items, bid value, and shipping value from Yahoo Auction Japan.</p>

      <form onSubmit={onSubmit} className="search-form">
        <input
          type="text"
          value={keyword}
          onChange={(event) => setKeyword(event.target.value)}
          placeholder="Search interested items"
          maxLength={80}
        />
        <button type="submit" disabled={loading}>
          {loading ? 'Loading...' : 'Load'}
        </button>
      </form>

      {error && <p className="error">{error}</p>}

      {dashboard && (
        <>
          <table>
            <thead>
              <tr>
                <th>Item</th>
                <th>Current Bid</th>
                <th>Shipping</th>
                <th>Total</th>
              </tr>
            </thead>
            <tbody>
              {dashboard.items.map((item) => {
                const currentBid = Number(item.currentBid ?? 0)
                const shippingCost = Number(item.shippingCost ?? 0)
                return (
                  <tr key={`${item.title}-${item.itemUrl}`}>
                    <td>
                      <a href={item.itemUrl} target="_blank" rel="noreferrer">
                        {item.title}
                      </a>
                    </td>
                    <td>{formatYen(currentBid)}</td>
                    <td>{formatYen(shippingCost)}</td>
                    <td>{formatYen(currentBid + shippingCost)}</td>
                  </tr>
                )
              })}
            </tbody>
          </table>

          <section className="summary">
            <p>
              <strong>Total Bid:</strong> {formatYen(Number(dashboard.totalBid ?? 0))}
            </p>
            <p>
              <strong>Total Shipping:</strong> {formatYen(Number(dashboard.totalShipping ?? 0))}
            </p>
            <p>
              <strong>Grand Total:</strong> {formatYen(Number(dashboard.totalCost ?? 0))}
            </p>
          </section>
        </>
      )}
    </main>
  )
}

export default App
